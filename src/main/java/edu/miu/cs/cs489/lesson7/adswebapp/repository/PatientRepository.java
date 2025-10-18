package edu.miu.cs.cs489.lesson7.adswebapp.repository;

import edu.miu.cs.cs489.lesson7.adswebapp.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

    @Query(value = "select p from Patient p")
    public List<Patient> getMyCustomListOfPatients();

    @Query(value = "select p from Patient p where p.firstName = :firstName and p.lastName = :lastName")
    public List<Patient> getPatientsByName(String firstName, String lastName);

    // Using Query methods
    public List<Patient> findPatientsByFirstNameContainingOrLastNameContainingOrPhoneNumberContainingOrEmailContaining(
            String firstName, String lastName, String phoneNumber, String email
    );

    // Search patients by any field containing the search string
    public List<Patient> findPatientsByFirstNameContainingOrLastNameContainingOrPhoneNumberContainingOrEmailContainingOrPrimaryAddress_StreetContainingOrPrimaryAddress_CityContainingOrPrimaryAddress_StateContaining(
            String firstName, String lastName, String phoneNumber, String email, String street, String city, String state
    );
}
