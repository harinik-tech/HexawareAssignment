
public class Main {

    public static void main(String[] args) {

        // Create patients
        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new Patient(102, "Priya");
        Patient p3 = new Patient(103, "Kavin");

        // Create doctors
        Doctor d1 = new Doctor(201, "Dr. Kumar", "Cardiology");
        Doctor d2 = new Doctor(202, "Dr. Priya", "Neurology");
        Doctor d3 = new Doctor(203, "Dr. Ravi", "Cardiology");

        // Create different visit objects
        Visit v1 = new OutPatientVisit(
                1, p1, d1, 1, 500);

        Visit v2 = new InPatientVisit(
                2, p2, d2, 1, 3, 2000, 3000);

        Visit v3 = new EmergencyVisit(
                3, p3, d3, 2, 4000, 1500);

        // Store visits in an array
        Visit[] visits = {v1, v2, v3};

        // Polymorphic loop
        System.out.println("===== HOSPITAL BILL SUMMARY =====");

        for (Visit visit : visits) {

            System.out.println("\nVisit ID: " + visit.getVisitId());

            System.out.println(
                    "Patient: " + visit.getPatient().getName());

            System.out.println(
                    "Doctor: " + visit.getDoctor().getName());

            System.out.println(
                    "Department: " + visit.getDoctor().getDepartment());

            System.out.println(
                    "Visit Type: " + visit.getVisitType());

            System.out.printf(
                    "Original Bill: Rs. %.2f%n",
                    visit.calculateBill());

            System.out.printf(
                    "Bill after 10%% Discount: Rs. %.2f%n",
                    visit.calculateBill(10));
        }

        // Department-wise monthly totals
        String[] departments = {
                "Cardiology", "Neurology"
        };

        // 2D array: rows = departments, columns = months
        double[][] monthlyTotals = new double[2][12];

        for (Visit visit : visits) {

            String department =
                    visit.getDoctor().getDepartment();

            int monthIndex = visit.getMonth() - 1;

            for (int i = 0; i < departments.length; i++) {

                if (department.equals(departments[i])) {

                    monthlyTotals[i][monthIndex] +=
                            visit.calculateBill();

                    break;
                }
            }
        }

        // Display department-wise monthly totals
        System.out.println("\n===== DEPARTMENT MONTHLY TOTALS =====");

        for (int i = 0; i < departments.length; i++) {

            System.out.println("\nDepartment: " + departments[i]);

            for (int j = 0; j < 12; j++) {

                if (monthlyTotals[i][j] > 0) {

                    System.out.printf(
                            "Month %d: Rs. %.2f%n",
                            j + 1, monthlyTotals[i][j]);
                }
            }
        }
    }
}
