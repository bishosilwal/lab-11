package edu.miu.cs.cs489.lesson7.adswebapp.dto.address;

public record AddressRequest(
        String street,
        String city,
        String state,
        String zipCode
) {
}
