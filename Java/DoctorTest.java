import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
// Assuming Doctor is in the same package or imported
public class DoctorTest {

    @Test
    public void testDoctorConstructorAndGetters() {
        Doctor doctor = new Doctor("Dr. Smith", "Cardiology", "123-456-7890", true);
        assertEquals("Dr. Smith", doctor.getName());
        assertEquals("Cardiology", doctor.getDepartment());
        assertEquals("123-456-7890", doctor.getContactInformation());
        assertEquals(true, doctor.isAvailable());
    }

    @Test
    public void testDoctorWithDifferentValues() {
        Doctor doctor = new Doctor("Dr. Jones", "Neurology", "987-654-3210", true);
        assertEquals("Dr. Jones", doctor.getName());
        assertEquals("Neurology", doctor.getDepartment());
        assertEquals("987-654-3210", doctor.getContactInformation());
        assertEquals(true, doctor.isAvailable());
    }

    @Test
    public void testToAddDoctor() {
        ArrayList<Doctor> doctors = new ArrayList<>();
        Doctor doctor1 = new Doctor("Dr. Brown", "Pediatrics", "555-555-5555", true);
        Doctor doctor2 = new Doctor("Dr. Green", "Orthopedics", "444-444-4444", true);
        doctors.add(doctor1);
        doctors.add(doctor2);
        assertEquals(2, doctors.size());
        assertEquals("Dr. Brown", doctors.get(0).getName());
    }

}