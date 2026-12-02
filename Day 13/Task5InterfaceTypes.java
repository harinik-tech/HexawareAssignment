
 // MARKER INTERFACE
interface VerifiedCustomer {
}

// Class implementing marker interface
class PremiumCustomer implements VerifiedCustomer {

    String name;

    PremiumCustomer(String name) {
        this.name = name;
    }
}

// FUNCTIONAL INTERFACE
@FunctionalInterface
interface WelcomeMessage {

    void display(String name);
}

public class Task5InterfaceTypes {

    public static void main(String[] args) {

        // Marker Interface demonstration
        System.out.println("MARKER INTERFACE");

        PremiumCustomer customer =
                new PremiumCustomer("Arun");

        if (customer instanceof VerifiedCustomer) {

            System.out.println(customer.name +
                    " is a Verified Customer");
        }


        // Functional Interface demonstration
        System.out.println("\nFUNCTIONAL INTERFACE");

        WelcomeMessage welcome = (name) -> {

            System.out.println("Welcome " + name);
        };

        welcome.display("Arun");

    }
}
