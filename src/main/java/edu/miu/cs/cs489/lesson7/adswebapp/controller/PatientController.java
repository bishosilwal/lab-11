package edu.miu.cs.cs489.lesson7.adswebapp.controller;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientRequest;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.exception.PatientNotFoundException;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Patient;
import edu.miu.cs.cs489.lesson7.adswebapp.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/adsweb/api/v1")
public class PatientController {

    private PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // 1. HTTP GET request: http://localhost:8080/adsweb/api/v1/patients
    @GetMapping(value = "/patients")
    public ResponseEntity<List<PatientResponse>> listPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    // 2. HTTP GET request: http://localhost:8080/adsweb/api/v1/patients/1
    @GetMapping(value = "/patients/{patientId}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Integer patientId) throws PatientNotFoundException {
        return ResponseEntity.ok(patientService.getPatientById(patientId));
    }

    // 3. HTTP POST request: http://localhost:8080/adsweb/api/v1/patients
    @PostMapping(value = "/patients")
    public ResponseEntity<PatientResponse> registerNewPatient(@Valid @RequestBody PatientRequest patientRequest) {
        return new ResponseEntity<>(patientService.addNewPatient(patientRequest), HttpStatus.CREATED);
    }

    // 4. HTTP PUT request: http://localhost:8080/adsweb/api/v1/patient/1
    @PutMapping(value = "/patient/{patientId}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Integer patientId,
                                                 @RequestBody Patient editedPatient) throws PatientNotFoundException {
        // First check if patient exists
        patientService.getPatientById(patientId);
        return new ResponseEntity<>(patientService.updatePatient(patientId, editedPatient), HttpStatus.OK);
    }

    // 5. HTTP DELETE request: http://localhost:8080/adsweb/api/v1/patient/1
    @DeleteMapping(value = "/patient/{patientId}")
    public ResponseEntity<Map<String, String>> deletePatient(@PathVariable Integer patientId) throws PatientNotFoundException {
        // First check if patient exists
        Patient patient = patientService.getPatientById(patientId);
        patientService.deletePatientById(patientId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Patient with ID " + patientId + " has been successfully deleted");
        response.put("patientName", patient.getFirstName() + " " + patient.getLastName());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 6. HTTP GET request: http://localhost:8080/adsweb/api/v1/patient/search/{searchString}
    @GetMapping(value = "/patient/search/{searchString}")
    public ResponseEntity<List<Patient>> searchPatient(@PathVariable String searchString) {
        return ResponseEntity.ok(patientService.searchPatient(searchString));
    }

}
