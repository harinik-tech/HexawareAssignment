
public class Doctor {

    private int doctorId;
    private String name;
    private String department;

    public Doctor(int doctorId, String name, String department) {
        this.doctorId = doctorId;
        this.name = name;
        this.department = department;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }
}

