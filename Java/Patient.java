public class Patient {
    private String name;
    private int age;
    private String contactInformation;
    private String reasonForVisit;

    public Patient(String name, int age, String contactInformation, String reasonForVisit) {
        this.name = name;
        this.age = age;
        this.contactInformation = contactInformation;
        this.reasonForVisit = reasonForVisit;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getContactInfomation() {
        return contactInformation;
    }
    @Override
    public String toString() {
        return "Name: " + name + " | Age: " + age + " | Contact: " + contactInformation + " | Reason for Visit: " + reasonForVisit;
    }

}