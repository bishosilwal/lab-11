package edu.miu.cs.cs489.lesson7.adswebapp.dto.address;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;

public record AddressResponse2(
        Integer addressId,
        String street,
        String city,
        String state,
        String zipCode,
        PatientResponse patient
) {
}
