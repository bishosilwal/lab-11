package edu.miu.cs.cs489.lesson7.adswebapp.controller;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientControllerUnitTest {

    @Mock
    private PatientService patientService;

    @InjectMocks
    private PatientController patientController;

    private List<PatientResponse> mockPatientResponses;

    @BeforeEach
    void setUp() {
        // Create mock patient responses
        AddressResponse address1 = new AddressResponse(1, "123 Main St", "Fairfield", "IA", "52556");
        AddressResponse address2 = new AddressResponse(2, "456 Oak Ave", "Des Moines", "IA", "50301");

        PatientResponse patient1 = new PatientResponse(1, "John", "Doe", "123-456-7890",
                "john.doe@email.com", LocalDate.of(1990, 5, 15), address1);
        PatientResponse patient2 = new PatientResponse(2, "Jane", "Smith", "987-654-3210",
                "jane.smith@email.com", LocalDate.of(1985, 8, 22), address2);

        mockPatientResponses = Arrays.asList(patient1, patient2);
    }

    @Test
    void testListPatients_ShouldReturnAllPatients() {
        // Arrange
        when(patientService.getAllPatients()).thenReturn(mockPatientResponses);

        // Act
        ResponseEntity<List<PatientResponse>> response = patientController.listPatients();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());

        // Verify the first patient
        PatientResponse firstPatient = response.getBody().get(0);
        assertEquals(1, firstPatient.patientId());
        assertEquals("John", firstPatient.firstName());
        assertEquals("Doe", firstPatient.lastName());
        assertEquals("123-456-7890", firstPatient.phoneNumber());
        assertEquals("john.doe@email.com", firstPatient.email());
        assertEquals(LocalDate.of(1990, 5, 15), firstPatient.dateOfBirth());
        assertNotNull(firstPatient.primaryAddress());
        assertEquals("123 Main St", firstPatient.primaryAddress().street());
        assertEquals("Fairfield", firstPatient.primaryAddress().city());
        assertEquals("IA", firstPatient.primaryAddress().state());
        assertEquals("52556", firstPatient.primaryAddress().zipCode());

        // Verify the second patient
        PatientResponse secondPatient = response.getBody().get(1);
        assertEquals(2, secondPatient.patientId());
        assertEquals("Jane", secondPatient.firstName());
        assertEquals("Smith", secondPatient.lastName());
        assertEquals("987-654-3210", secondPatient.phoneNumber());
        assertEquals("jane.smith@email.com", secondPatient.email());
        assertEquals(LocalDate.of(1985, 8, 22), secondPatient.dateOfBirth());
        assertNotNull(secondPatient.primaryAddress());
        assertEquals("456 Oak Ave", secondPatient.primaryAddress().street());
        assertEquals("Des Moines", secondPatient.primaryAddress().city());
        assertEquals("IA", secondPatient.primaryAddress().state());
        assertEquals("50301", secondPatient.primaryAddress().zipCode());

        // Verify that the service method was called exactly once
        verify(patientService, times(1)).getAllPatients();
    }

    @Test
    void testListPatients_WhenNoPatientsExist_ShouldReturnEmptyList() {
        // Arrange
        when(patientService.getAllPatients()).thenReturn(Arrays.asList());

        // Act
        ResponseEntity<List<PatientResponse>> response = patientController.listPatients();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        // Verify that the service method was called exactly once
        verify(patientService, times(1)).getAllPatients();
    }
}
