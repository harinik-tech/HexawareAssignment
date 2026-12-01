
public abstract class Visit {

    private final int visitId;
    private Patient patient;
    private Doctor doctor;
    private VisitType visitType;
    private int month;

    public Visit(int visitId, Patient patient, Doctor doctor,
                 VisitType visitType, int month) {

        this.visitId = visitId;
        this.patient = patient;
        this.doctor = doctor;
        this.visitType = visitType;
        this.month = month;
    }

    // Original bill
    public abstract double calculateBill();

    // Overloaded bill with discount
    public double calculateBill(double discountPercentage) {

        double originalBill = calculateBill();

        return originalBill -
               (originalBill * discountPercentage / 100);
    }

    public int getVisitId() {
        return visitId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public int getMonth() {
        return month;
    }
}
