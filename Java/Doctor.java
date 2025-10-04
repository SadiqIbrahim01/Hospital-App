public class Doctor {
    private String name;
    private String department;
    private String contactInformation;
    private boolean isAvailable;

    public Doctor(String name, String department, String contactInformation, boolean isAvailable) {
        this.name = name;
        this.department = department;
        this.contactInformation = contactInformation;
        this.isAvailable = true;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getContactInformation() {
        return contactInformation;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public boolean setAvailable(boolean isAvailable) {
        this.isAvailable = false;
        return this.isAvailable;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Department: " + department + " | Contact: " + contactInformation;
    }

   
}