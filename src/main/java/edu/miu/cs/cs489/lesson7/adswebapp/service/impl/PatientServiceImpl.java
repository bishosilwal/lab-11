package edu.miu.cs.cs489.lesson7.adswebapp.service.impl;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientRequest;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.exception.PatientNotFoundException;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Address;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Patient;
import edu.miu.cs.cs489.lesson7.adswebapp.repository.PatientRepository;
import edu.miu.cs.cs489.lesson7.adswebapp.service.PatientService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll(Sort.by("lastName"))
                .stream()
                .map(p -> new PatientResponse(
                        p.getPatientId(),
                        p.getFirstName(),
                        p.getLastName(),
                        p.getPhoneNumber(),
                        p.getEmail(),
                        p.getDateOfBirth(),
                        (p.getPrimaryAddress() != null) ? new AddressResponse(
                                p.getPrimaryAddress().getAddressId(),
                                p.getPrimaryAddress().getStreet(),
                                p.getPrimaryAddress().getCity(),
                                p.getPrimaryAddress().getState(),
                                p.getPrimaryAddress().getZipCode()
                        ) : null
                )).toList();
    }

    @Override
    public PatientResponse addNewPatient(PatientRequest patientRequest) {
        var newPatient = new Patient(null,
                patientRequest.firstName(),
                patientRequest.lastName(),
                patientRequest.phoneNumber(),
                patientRequest.email(),
                patientRequest.dateOfBirth(),
                new Address(null,
                        patientRequest.primaryAddress().street(),
                        patientRequest.primaryAddress().city(),
                        patientRequest.primaryAddress().state(),
                        patientRequest.primaryAddress().zipCode(),
                        null));
        var savedPatient = patientRepository.save(newPatient);
        return new PatientResponse(
                savedPatient.getPatientId(),
                savedPatient.getFirstName(),
                savedPatient.getLastName(),
                savedPatient.getPhoneNumber(),
                savedPatient.getEmail(),
                savedPatient.getDateOfBirth(),
                new AddressResponse(
                        savedPatient.getPrimaryAddress().getAddressId(),
                        savedPatient.getPrimaryAddress().getStreet(),
                        savedPatient.getPrimaryAddress().getCity(),
                        savedPatient.getPrimaryAddress().getState(),
                        savedPatient.getPrimaryAddress().getZipCode()
                )
        );
    }

    @Override
    public Patient getPatientById(Integer patientId) throws PatientNotFoundException {
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(String.format("Error: Patient with Id, %d, is not found",
                        patientId)));
    }

    @Override
    public Patient updatePatient(Integer patientId, Patient editedPatient) {
        var patient = patientRepository.findById(patientId).orElse(null);
        if (patient != null) {
            patient.setFirstName(editedPatient.getFirstName());
            patient.setLastName(editedPatient.getLastName());
            patient.setPhoneNumber(editedPatient.getPhoneNumber());
            patient.setEmail(editedPatient.getEmail());
            patient.setDateOfBirth(editedPatient.getDateOfBirth());
            if (patient.getPrimaryAddress() != null) {
                var address = patient.getPrimaryAddress();
                address.setStreet(editedPatient.getPrimaryAddress().getStreet());
                address.setCity(editedPatient.getPrimaryAddress().getCity());
                address.setState(editedPatient.getPrimaryAddress().getState());
                address.setZipCode(editedPatient.getPrimaryAddress().getZipCode());
            } else {
                var newAddress = new Address(null,
                        editedPatient.getPrimaryAddress().getStreet(),
                        editedPatient.getPrimaryAddress().getCity(),
                        editedPatient.getPrimaryAddress().getState(),
                        editedPatient.getPrimaryAddress().getZipCode(),
                        patient);
                patient.setPrimaryAddress(newAddress);
            }
            return patientRepository.save(patient);
        } else {
            return null;
        }
    }

    @Override
    public void deletePatientById(Integer patientId) {
        patientRepository.deleteById(patientId);
    }

    @Override
    public List<Patient> searchPatient(String searchString) {
        return patientRepository.findPatientsByFirstNameContainingOrLastNameContainingOrPhoneNumberContainingOrEmailContainingOrPrimaryAddress_StreetContainingOrPrimaryAddress_CityContainingOrPrimaryAddress_StateContaining(
                searchString, searchString, searchString, searchString, searchString, searchString, searchString
        );
    }
}
