package edu.miu.cs.cs489.lesson7.adswebapp.controller;

import edu.miu.cs.cs489.lesson7.adswebapp.dto.address.AddressResponse2;
import edu.miu.cs.cs489.lesson7.adswebapp.service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/adsweb/api/v1")
public class AddressController {

    private AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // 7. HTTP GET request: http://localhost:8080/adsweb/api/v1/addresses
    @GetMapping(value = "/addresses")
    public ResponseEntity<List<AddressResponse2>> listAddresses() {
        return ResponseEntity.ok(addressService.getAllAddresses());
    }

}
