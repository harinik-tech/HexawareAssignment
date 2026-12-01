
public class InPatientVisit extends Visit {

    private int days;
    private double dailyBedCharge;
    private double treatmentCharge;

    public InPatientVisit(int visitId, Patient patient,
                         Doctor doctor, int month,
                         int days, double dailyBedCharge,
                         double treatmentCharge) {

        super(visitId, patient, doctor,
              VisitType.INPATIENT, month);

        this.days = days;
        this.dailyBedCharge = dailyBedCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    public double calculateBill() {
        return (days * dailyBedCharge) + treatmentCharge;
    }
}
