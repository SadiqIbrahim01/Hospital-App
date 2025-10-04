public class Appointment {
    private String appointmentDate;

    public Appointment(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    public String getAppointmentDate() {
        return appointmentDate;
    }
    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    @Override
    public String toString() {
        return "Appointment Date " + appointmentDate;
    }
}