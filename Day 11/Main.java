
import java.util.Scanner;

public class Main {

    // Slab rates
    static final double RATE1 = 2.0;
    static final double RATE2 = 3.0;
    static final double RATE3 = 5.0;
    static final double RATE4 = 7.0;

    // Task 1: Calculate electricity charge
    static double calculateBill(int units) {

        double amount = 0;

        if (units <= 0) {
            amount = 0;
        }
        else if (units <= 100) {
            amount = units * RATE1;
        }
        else if (units <= 200) {
            amount = (100 * RATE1)
                   + (units - 100) * RATE2;
        }
        else if (units <= 400) {
            amount = (100 * RATE1)
                   + (100 * RATE2)
                   + (units - 200) * RATE3;
        }
        else {
            amount = (100 * RATE1)
                   + (100 * RATE2)
                   + (200 * RATE3)
                   + (units - 400) * RATE4;
        }

        return amount;
    }

    // Task 2: Fixed charge using switch expression
    static double getFixedCharge(String category) {

        return switch (category.toLowerCase()) {

            case "domestic" -> 50.0;

            case "commercial" -> 100.0;

            case "industrial" -> 150.0;

            default -> -1.0;
        };
    }

    // Task 3: Calculate surcharge and rebate
    static void displayFinalBill(
            int units,
            String category,
            boolean latePayment,
            boolean onlinePayment) {

        double energyCharge = calculateBill(units);
        double fixedCharge = getFixedCharge(category);

        double baseAmount = energyCharge + fixedCharge;

        double surcharge = latePayment
                ? baseAmount * 0.05 : 0;

        double rebate = onlinePayment
                ? baseAmount * 0.02 : 0;

        // Operator precedence:
        // Multiplication is performed before addition/subtraction.
        double finalAmount = baseAmount + surcharge - rebate;

        System.out.println("\n------ ELECTRICITY BILL ------");
        System.out.println("Units Consumed: " + units);
        System.out.println("Category: " + category);
        System.out.printf("Energy Charge: Rs. %.2f%n", energyCharge);
        System.out.printf("Fixed Charge: Rs. %.2f%n", fixedCharge);
        System.out.printf("Late Surcharge: Rs. %.2f%n", surcharge);
        System.out.printf("Online Rebate: Rs. %.2f%n", rebate);
        System.out.printf("Final Bill: Rs. %.2f%n", finalAmount);
    }

    // Task 4: 12-month statement using for loop
    static void monthlyStatement(
            Scanner sc, String category) {

        System.out.println("\n--- 12 MONTH ELECTRICITY STATEMENT ---");

        double yearlyTotal = 0;

        for (int month = 1; month <= 12; month++) {

            System.out.print("Enter units for month "
                    + month + ": ");

            int units = sc.nextInt();

            double energy = calculateBill(units);
            double total = energy + getFixedCharge(category);

            yearlyTotal += total;

            System.out.printf(
                    "Month %d Bill: Rs. %.2f%n",
                    month, total);
        }

        System.out.printf(
                "Yearly Total: Rs. %.2f%n",
                yearlyTotal);
    }

    // Task 4: Read meter readings using do-while
    static void readMeterReadings(Scanner sc) {

        int reading;
        int count = 0;

        System.out.println("\n--- METER READINGS ---");

        do {

            System.out.print(
                    "Enter meter reading (0 to stop): ");

            reading = sc.nextInt();

            if (reading != 0) {
                System.out.println(
                        "Meter Reading: " + reading);

                count++;
            }

        } while (reading != 0);

        System.out.println(
                "Total readings entered: " + count);
    }

    // Task 5: Primitive casting examples
    static void castingExamples() {

        System.out.println("\n--- PRIMITIVE CASTING ---");

        // Integer division
        int a = 5;
        int b = 2;

        System.out.println("Integer Division: " + (a / b));

        // Correct division
        double result = (double) a / b;

        System.out.println("Correct Division: " + result);

        // Integer overflow
        int max = Integer.MAX_VALUE;

        System.out.println("Overflow Result: " + (max + 1));

        // Double to int casting
        double value = 9.75;

        int converted = (int) value;

        System.out.println("Double to Int: " + converted);

        // Correct handling using Math.round()
        long rounded = Math.round(value);

        System.out.println("Rounded Value: " + rounded);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("UTILITY BILLING CALCULATOR");

        // Consumer category
        System.out.print(
                "Enter category (domestic/commercial/industrial): ");

        String category = sc.next().toLowerCase();

        while (getFixedCharge(category) < 0) {

            System.out.print(
                    "Invalid category. Enter again: ");

            category = sc.next().toLowerCase();
        }

        // Electricity units
        System.out.print("Enter units consumed: ");

        int units = sc.nextInt();

        // Payment details
        System.out.print("Is payment late? (yes/no): ");

        boolean late = sc.next().equalsIgnoreCase("yes");

        System.out.print("Is payment online? (yes/no): ");

        boolean online = sc.next().equalsIgnoreCase("yes");

        // Display final bill
        displayFinalBill(units, category, late, online);

        // 12-month statement
        monthlyStatement(sc, category);

        // Meter readings
        readMeterReadings(sc);

        // Casting examples
        castingExamples();

        sc.close();
    }
}
