import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class PatientTest {

    @Test
    public void testPatientConstructorAndGetters() {
        Patient patient = new Patient("John Doe", 30, "john@example.com");
        assertEquals("John Doe", patient.getName());
        assertEquals(30, patient.getAge());
        assertEquals("john@example.com", patient.getContactInfomation());
    }

   
}