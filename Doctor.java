package practice;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private String contact;
    private double consultationFee;

    // Constructor
    public Doctor(String name, String specialization,
                  String contact, double consultationFee) {

        this.name = name;
        this.specialization = specialization;
        this.contact = contact;
        this.consultationFee = consultationFee;
    }

    // Getters
    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getContact() {
        return contact;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    // Setter
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }
}