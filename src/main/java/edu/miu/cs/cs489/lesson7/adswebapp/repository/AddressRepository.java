package edu.miu.cs.cs489.lesson7.adswebapp.repository;

import edu.miu.cs.cs489.lesson7.adswebapp.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {

}
