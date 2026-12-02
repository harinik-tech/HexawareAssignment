
public class Task3StringOperations {

    public static void main(String[] args) {

        // 1. trim() and case normalization
        System.out.println("1. EMAIL CLEANING");

        String email = "  ARUN@GMAIL.COM  ";

        String cleanEmail = email.trim().toLowerCase();

        System.out.println("Original: " + email);
        System.out.println("Cleaned: " + cleanEmail);


        // 2. Split full name
        System.out.println("\n2. SPLIT FULL NAME");

        String fullName = "Arun Kumar";

        String[] names = fullName.split(" ");

        System.out.println("First Name: " + names[0]);
        System.out.println("Last Name: " + names[1]);


        // 3. Mask phone number
        System.out.println("\n3. MASK PHONE NUMBER");

        String phone = "9876543210";

        String maskedPhone = "XXXXXX" +
                phone.substring(phone.length() - 4);

        System.out.println("Original: " + phone);
        System.out.println("Masked: " + maskedPhone);


        // 4. String immutability
        System.out.println("\n4. STRING IMMUTABILITY");

        String s = "Hello";

        s.concat(" World");

        System.out.println("Without assignment: " + s);

        s = s.concat(" World");

        System.out.println("With assignment: " + s);


        // 5. String Constant Pool
        System.out.println("\n5. STRING CONSTANT POOL");

        String a = "Java";

        String b = "Java";

        String c = new String("Java");

        System.out.println("a == b: " + (a == b));

        System.out.println("a == c: " + (a == c));

        System.out.println("a.equals(c): " + a.equals(c));

    }
}
