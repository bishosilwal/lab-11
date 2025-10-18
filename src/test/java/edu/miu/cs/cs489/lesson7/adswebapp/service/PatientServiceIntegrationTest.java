package edu.miu.cs.cs489.lesson7.adswebapp.service;

import edu.miu.cs.cs489.lesson7.adswebapp.exception.PatientNotFoundException;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Address;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Patient;
import edu.miu.cs.cs489.lesson7.adswebapp.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class PatientServiceIntegrationTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private PatientRepository patientRepository;

    private PatientService patientService;

    @BeforeEach
    void setUp() {
        patientService = new edu.miu.cs.cs489.lesson7.adswebapp.service.impl.PatientServiceImpl(patientRepository);
    }

    @Test
    void testFindPatientById_WhenPatientExists_ShouldReturnPatient() throws PatientNotFoundException {
        // Arrange
        Address address = new Address(null, "123 Main St", "Fairfield", "IA", "52556", null);
        Patient patient = new Patient(null, "John", "Doe", "123-456-7890", "john.doe@email.com",
                LocalDate.of(1990, 5, 15), address);

        Patient savedPatient = entityManager.persistAndFlush(patient);
        entityManager.clear();

        // Act
        Patient foundPatient = patientService.getPatientById(savedPatient.getPatientId());

        // Assert
        assertNotNull(foundPatient);
        assertEquals(savedPatient.getPatientId(), foundPatient.getPatientId());
        assertEquals("John", foundPatient.getFirstName());
        assertEquals("Doe", foundPatient.getLastName());
        assertEquals("123-456-7890", foundPatient.getPhoneNumber());
        assertEquals("john.doe@email.com", foundPatient.getEmail());
        assertEquals(LocalDate.of(1990, 5, 15), foundPatient.getDateOfBirth());
        assertNotNull(foundPatient.getPrimaryAddress());
        assertEquals("123 Main St", foundPatient.getPrimaryAddress().getStreet());
        assertEquals("Fairfield", foundPatient.getPrimaryAddress().getCity());
        assertEquals("IA", foundPatient.getPrimaryAddress().getState());
        assertEquals("52556", foundPatient.getPrimaryAddress().getZipCode());
    }

    @Test
    void testFindPatientById_WhenPatientDoesNotExist_ShouldThrowPatientNotFoundException() {
        // Arrange
        Integer nonExistentPatientId = 999;

        // Act & Assert
        PatientNotFoundException exception = assertThrows(PatientNotFoundException.class,
                () -> patientService.getPatientById(nonExistentPatientId));

        assertEquals("Error: Patient with Id, 999, is not found", exception.getMessage());
    }
}
