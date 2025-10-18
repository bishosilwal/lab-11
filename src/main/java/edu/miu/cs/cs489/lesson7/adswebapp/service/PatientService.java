package edu.miu.cs.cs489.lesson7.adswebapp.service;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientRequest;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.exception.PatientNotFoundException;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Patient;

import java.util.List;

public interface PatientService {

    List<PatientResponse> getAllPatients();

    PatientResponse addNewPatient(PatientRequest patientRequest);

    Patient getPatientById(Integer patientId) throws PatientNotFoundException;

    Patient updatePatient(Integer patientId, Patient editedPatient);

    void deletePatientById(Integer patientId);

    List<Patient> searchPatient(String searchString);

}
