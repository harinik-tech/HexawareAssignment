
import java.util.HashSet;
import java.util.Set;

class Customer {

    private int id;
    private String name;
    private String email;

    // Constructor
    Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email.trim().toLowerCase();
    }

    // Compare customers using email
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Customer other = (Customer) obj;

        return email.equals(other.email);
    }

    // Generate hash code using email
    @Override
    public int hashCode() {
        return email.hashCode();
    }

    // Display customer details
    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Email: " + email;
    }
}

public class Task1CustomerDeduplication {

    public static void main(String[] args) {

        Set<Customer> customers = new HashSet<>();

        customers.add(new Customer(1, "Arun", "arun@gmail.com"));
        customers.add(new Customer(2, "Arun Kumar", "ARUN@gmail.com"));
        customers.add(new Customer(3, "Priya", "priya@gmail.com"));
        customers.add(new Customer(4, "Arun", "arun@gmail.com"));

        System.out.println("Customer Records:");

        for (Customer c : customers) {
            System.out.println(c);
        }

        System.out.println("Total Unique Customers: "
                           + customers.size());
    }
}
