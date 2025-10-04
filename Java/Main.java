import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
public class Main {
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static Queue<Patient> patientQueue = new LinkedList<>();
    private static Queue<Appointment> appointmentQueue = new LinkedList<>();
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  
        int choice;
        do {
            MainAppMenu();
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); 

            switch(choice) {
                case 1: addDoctor(input, doctors); break;
                case 2: viewDoctors(); break;
                case 3: addPatient(input, patients); break;
                case 4: scheduleAppointment(input, patientQueue, appointmentQueue); break;
                case 5: viewPatients(); break;
                case 0: System.out.println("Exiting..."); break;
            }
        } while (choice != 0);
        input.close();
    }
    public static void MainAppMenu() {
        System.out.println("Welcome to HealthLine App");
        System.out.println("1. Register Doctor");
        System.out.println("2. View Doctors");
        System.out.println("3. Register Patient");
        System.out.println("4. Schedule Appointment");
        System.out.println("5. View Patients");
        System.out.println("0. Exit");
    }
    public static void addDoctor(Scanner input, ArrayList<Doctor> doctors) {
        System.out.print("Enter doctor's name: ");
        String name = input.nextLine();
        System.out.print("Enter department: ");
        String department = input.nextLine();
        System.out.print("Enter contact information: ");
        String contact = input.nextLine();
        Doctor doctor = new Doctor(name, department, contact, true);
        doctors.add(doctor);
        System.out.println("Doctor added successfully!");
        System.out.println("Total Doctors: " + doctors.size());
    }
    public void testDoctorWithDifferentValues() {
        Doctor doctor2 = new Doctor("Dr. Jones", "Neurology", "987-654-3210", true);
        System.out.println("Doctor Name: " + doctor2.getName());
        System.out.println("Department: " + doctor2.getDepartment());
        System.out.println("Contact Information: " + doctor2.getContactInformation());
    }
    public static void viewDoctors() {
        System.out.println("List of Doctors:");
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }
    public static void addPatient(Scanner input, ArrayList<Patient> patients) {
        System.out.print("Enter patient's name: ");
        String name = input.nextLine();
        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine(); 
        System.out.print("Enter contact information: ");
        String contact = input.nextLine();
        System.out.print("Reason for visit: ");
        String reason = input.nextLine();
        Patient patient = new Patient(name, age, contact, reason);
        patientQueue.add(patient);
        System.out.println("Patient added successfully!");
        System.out.println("Total Patients: " + patientQueue.size());
    }
    public static void viewPatients() {
        System.out.println("List of Patients:");
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }       
    public static void scheduleAppointment(Scanner input, Queue<Patient> patientQueue, Queue<Appointment> appointmentQueue) {
        if (patientQueue.isEmpty()) {
            System.out.println("No patients in the queue.");
            return;
        }
        Patient nextPatient = patientQueue.poll();
        System.out.println("Scheduling appointment for: " + nextPatient.getName());
        System.out.print("Enter doctor's name for the appointment: ");
        String doctorName = input.nextLine();
        for (Doctor doc : doctors) {
        
            if (doc.getName().equalsIgnoreCase(doctorName) && doc.isAvailable()) {
                System.out.println("Appointment scheduled with Dr. " + doc.getName());
                doc.setAvailable(false);
                break;
            } else {
                System.out.println("Doctor not found or not available.");
                return;
            }
        }
        System.out.print("Enter appointment date: ");
        String appointmentDate = input.nextLine();
        System.out.println("Appointment scheduled for " + nextPatient.getName() + " on " + appointmentDate);
        Appointment appointment = new Appointment(appointmentDate);
        appointmentQueue.add(appointment);
    }

}