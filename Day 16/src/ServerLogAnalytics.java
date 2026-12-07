
import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.*;

public class ServerLogAnalytics {

    // STEP 1: Create LogEntry record
    record LogEntry(
        LocalDateTime timestamp,
        String level,
        String service,
        double responseTime,
        String message
    ) {

        // Parse one log line
        static Optional<LogEntry> parse(String line) {

            try {
                String[] parts = line.split("\\|", 5);

                if (parts.length != 5) {
                    return Optional.empty();
                }

                LocalDateTime time =
                    LocalDateTime.parse(parts[0]);

                String level = parts[1].trim();
                String service = parts[2].trim();

                double response =
                    Double.parseDouble(parts[3].trim());

                String message = parts[4].trim();

                if (level.isEmpty() || service.isEmpty()
                        || message.isEmpty()
                        || !Double.isFinite(response)
                        || response < 0) {
                    return Optional.empty();
                }

                return Optional.of(
                    new LogEntry(
                        time, level, service,
                        response, message
                    )
                );

            } catch (Exception e) {
                return Optional.empty();
            }
        }
    }

    // STEP 2: Read file and handle malformed lines
    static List<LogEntry> readLogs(String file)
            throws IOException {

        AtomicInteger malformed = new AtomicInteger(0);

        List<LogEntry> entries;

        try (Stream<String> lines =
                Files.lines(Paths.get(file))) {

            entries = lines
                .map(line -> {
                    Optional<LogEntry> result =
                        LogEntry.parse(line);

                    if (result.isEmpty()) {
                        malformed.incrementAndGet();
                    }

                    return result;
                })
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
        }

        System.out.println(
            "Malformed lines: " + malformed.get()
        );

        return entries;
    }

    public static void main(String[] args)
            throws IOException {

        String file = "server.log";

        List<LogEntry> logs = readLogs(file);

        System.out.println("\n===== SERVER LOG ANALYTICS =====");

        // STEP 3: Filter, map, sorted, distinct and limit
        System.out.println(
            "\n1. FIRST 10 DISTINCT ERROR MESSAGES"
        );

        logs.stream()
            .filter(e -> e.level().equalsIgnoreCase("ERROR"))
            .map(e -> e.message())
            .flatMap(message ->
                Arrays.stream(message.split("(?<=\\s)(?=\\S)"))
            )
            .map(String::trim)
            .filter(word -> !word.isEmpty())
            .sorted()
            .distinct()
            .limit(10)
            .forEach(System.out::println);

        // STEP 4: Count errors per hour
        System.out.println(
            "\n2. ERRORS PER HOUR"
        );

        Map<LocalDateTime, Long> errorsPerHour =
            logs.stream()
                .filter(e ->
                    e.level().equalsIgnoreCase("ERROR")
                )
                .collect(
                    Collectors.groupingBy(
                        e -> e.timestamp().truncatedTo(
                            ChronoUnit.HOURS
                        ),
                        TreeMap::new,
                        Collectors.counting()
                    )
                );

        errorsPerHour.forEach((hour, count) ->
            System.out.println(hour + " : " + count)
        );

        // STEP 5: Average response time per service
        System.out.println(
            "\n3. AVERAGE RESPONSE TIME PER SERVICE"
        );

        Map<String, Double> averageResponse =
            logs.stream()
                .collect(
                    Collectors.groupingBy(
                        e -> e.service(),
                        TreeMap::new,
                        Collectors.averagingDouble(
                            e -> e.responseTime()
                        )
                    )
                );

        averageResponse.forEach((service, average) ->
            System.out.printf(
                "%s : %.2f ms%n", service, average
            )
        );

        // STEP 6: Find maximum using reduce()
        System.out.println(
            "\n4. MAXIMUM RESPONSE TIME USING REDUCE"
        );

        double maxReduce =
            logs.stream()
                .map(e -> e.responseTime())
                .reduce(0.0, Math::max);

        System.out.println(
            "Maximum using reduce(): "
            + maxReduce + " ms"
        );

        // STEP 7: Find maximum using max()
        double maxMethod =
            logs.stream()
                .mapToDouble(e -> e.responseTime())
                .max()
                .orElse(0.0);

        System.out.println(
            "Maximum using max(): "
            + maxMethod + " ms"
        );

        // STEP 8: Print service list using joining()
        System.out.println(
            "\n5. SERVICE LIST"
        );

        String services =
            logs.stream()
                .map(e -> e.service())
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println(services);

        // STEP 9: Compare stream and loop on 100000 lines
        System.out.println(
            "\n6. STREAM VS LOOP PERFORMANCE"
        );

        comparePerformance(logs);

        // STEP 10: Parallel stream
        System.out.println(
            "\n7. PARALLEL STREAM RESULT"
        );

        long parallelErrors =
            logs.parallelStream()
                .filter(e ->
                    e.level().equalsIgnoreCase("ERROR")
                )
                .count();

        System.out.println(
            "Total errors using parallel stream: "
            + parallelErrors
        );
    }

    // Generate 100000 log lines for testing
    static void generateLargeFile(
            String file, int count) throws IOException {

        try (BufferedWriter writer =
                Files.newBufferedWriter(Paths.get(file))) {

            for (int i = 0; i < count; i++) {

                String level =
                    (i % 3 == 0) ? "ERROR" : "INFO";

                String service =
                    (i % 2 == 0) ? "PaymentService"
                                 : "OrderService";

                writer.write(
                    "2026-12-07T09:00:00|"
                    + level + "|"
                    + service + "|"
                    + (100 + i % 1000)
                    + "|Sample server message"
                );

                writer.newLine();
            }
        }
    }

    // Compare stream and traditional loop
    static void comparePerformance(
            List<LogEntry> logs) throws IOException {

        String largeFile = "large-server.log";

        generateLargeFile(largeFile, 100000);

        // Stream version
        long startStream = System.nanoTime();

        long streamCount;

        try (Stream<String> lines =
                Files.lines(Paths.get(largeFile))) {

            streamCount = lines
                .map(LogEntry::parse)
                .flatMap(Optional::stream)
                .filter(e ->
                    e.level().equalsIgnoreCase("ERROR")
                )
                .count();
        }

        long endStream = System.nanoTime();

        // Traditional loop version
        long startLoop = System.nanoTime();

        long loopCount = 0;

        try (BufferedReader reader =
                Files.newBufferedReader(
                    Paths.get(largeFile))) {

            String line;

            while ((line = reader.readLine()) != null) {

                Optional<LogEntry> entry =
                    LogEntry.parse(line);

                if (entry.isPresent()
                        && entry.get().level()
                            .equalsIgnoreCase("ERROR")) {

                    loopCount++;
                }
            }
        }

        long endLoop = System.nanoTime();

        System.out.println(
            "Total records: 100000"
        );

        System.out.println(
            "Stream error count: " + streamCount
        );

        System.out.println(
            "Loop error count: " + loopCount
        );

        System.out.printf(
            "Stream time: %.3f ms%n",
            (endStream - startStream) / 1_000_000.0
        );

        System.out.printf(
            "Loop time: %.3f ms%n",
            (endLoop - startLoop) / 1_000_000.0
        );

        // Parallel stream performance
        long startParallel = System.nanoTime();

        long parallelCount;

        try (Stream<String> lines =
                Files.lines(Paths.get(largeFile))) {

            parallelCount = lines
                .parallel()
                .map(LogEntry::parse)
                .flatMap(Optional::stream)
                .filter(e ->
                    e.level().equalsIgnoreCase("ERROR")
                )
                .count();
        }

        long endParallel = System.nanoTime();

        System.out.println(
            "Parallel stream error count: "
            + parallelCount
        );

        System.out.printf(
            "Parallel stream time: %.3f ms%n",
            (endParallel - startParallel) / 1_000_000.0
        );
    }
}
