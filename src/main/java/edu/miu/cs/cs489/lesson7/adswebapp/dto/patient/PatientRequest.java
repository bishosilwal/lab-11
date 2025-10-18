package edu.miu.cs.cs489.lesson7.adswebapp.dto.patient;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressRequest;

import java.time.LocalDate;

public record PatientRequest(
        String firstName,
        String lastName,
        String phoneNumber,
        String email,
        LocalDate dateOfBirth,
        AddressRequest primaryAddress
) {
}
