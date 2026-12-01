
public class OutPatientVisit extends Visit {

    private double consultationCharge;

    public OutPatientVisit(int visitId, Patient patient,
                          Doctor doctor, int month,
                          double consultationCharge) {

        super(visitId, patient, doctor,
              VisitType.OUTPATIENT, month);

        this.consultationCharge = consultationCharge;
    }

    @Override
    public double calculateBill() {
        return consultationCharge;
    }
}
