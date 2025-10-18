package edu.miu.cs.cs489.lesson7.adswebapp.dto.patient;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressResponse;

import java.time.LocalDate;

public record PatientResponse(
        Integer patientId,
        String firstName,
        String lastName,
        String phoneNumber,
        String email,
        LocalDate dateOfBirth,
        AddressResponse primaryAddress
) {
}
