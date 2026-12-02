
import java.util.Objects;

// Normal Java class
class ManualCustomer {

    private int id;
    private String name;
    private String email;

    ManualCustomer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof ManualCustomer))
            return false;

        ManualCustomer other = (ManualCustomer) obj;

        return id == other.id &&
               name.equals(other.name) &&
               email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email);
    }

    @Override
    public String toString() {
        return "ManualCustomer[id=" + id +
               ", name=" + name +
               ", email=" + email + "]";
    }
}

// Record version
record CustomerRecord(int id, String name, String email) {
}

public class Task2CustomerRecord {

    public static void main(String[] args) {

        ManualCustomer c1 =
            new ManualCustomer(1, "Arun", "arun@gmail.com");

        ManualCustomer c2 =
            new ManualCustomer(1, "Arun", "arun@gmail.com");

        System.out.println("NORMAL CLASS:");

        System.out.println(c1);
        System.out.println("Equals: " + c1.equals(c2));
        System.out.println("HashCode: " + c1.hashCode());

        CustomerRecord r1 =
            new CustomerRecord(1, "Arun", "arun@gmail.com");

        CustomerRecord r2 =
            new CustomerRecord(1, "Arun", "arun@gmail.com");

        System.out.println("\nRECORD:");

        System.out.println(r1);
        System.out.println("Equals: " + r1.equals(r2));
        System.out.println("HashCode: " + r1.hashCode());

        System.out.println("Name: " + r1.name());
    }
}
