package edu.miu.cs.cs489.lesson7.adswebapp.service.impl;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressResponse2;
import edu.miu.cs.cs489.lesson7.adswebapp.dto.patient.PatientResponse;
import edu.miu.cs.cs489.lesson7.adswebapp.model.Address;
import edu.miu.cs.cs489.lesson7.adswebapp.repository.AddressRepository;
import edu.miu.cs.cs489.lesson7.adswebapp.service.AddressService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    private AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public List<AddressResponse2> getAllAddresses() {
        return addressRepository.findAll(Sort.by("city"))
                .stream()
                .map(a -> new AddressResponse2(
                        a.getAddressId(),
                        a.getStreet(),
                        a.getCity(),
                        a.getState(),
                        a.getZipCode(),
                        (a.getPatient() != null) ? new PatientResponse(
                                a.getPatient().getPatientId(),
                                a.getPatient().getFirstName(),
                                a.getPatient().getLastName(),
                                a.getPatient().getPhoneNumber(),
                                a.getPatient().getEmail(),
                                a.getPatient().getDateOfBirth(),
                                null // Don't include nested address to avoid circular reference
                        ) : null
                )).toList();
    }
}
