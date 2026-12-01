
public class EmergencyVisit extends Visit {

    private double baseCharge;
    private double emergencySurcharge;

    public EmergencyVisit(int visitId, Patient patient,
                         Doctor doctor, int month,
                         double baseCharge,
                         double emergencySurcharge) {

        super(visitId, patient, doctor,
              VisitType.EMERGENCY, month);

        this.baseCharge = baseCharge;
        this.emergencySurcharge = emergencySurcharge;
    }

    @Override
    public double calculateBill() {
        return baseCharge + emergencySurcharge;
    }
}
