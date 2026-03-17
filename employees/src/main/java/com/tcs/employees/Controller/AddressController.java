package com.tcs.employees.Controller;

import com.tcs.employees.DTO.AddressDTO;
import com.tcs.employees.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/{id}")
    public ResponseEntity<?> createAddress(@PathVariable Long id, @RequestBody AddressDTO request) {
        AddressDTO createdAddress = addressService.createAddress(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAddress);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAddressById(@PathVariable Long id) {
        AddressDTO address = addressService.getAddressById(id);
        return ResponseEntity.ok(address);
    }

    @GetMapping
    public ResponseEntity<?> getAllAddresses() {
        List<AddressDTO> addresses = addressService.getAllAddresses();
        return ResponseEntity.ok(addresses);
    }

    @PutMapping("/{id}/{addressId}")
    public ResponseEntity<?> updateAddress(@PathVariable Long id, @PathVariable Long addressId, @RequestBody AddressDTO request) {
        AddressDTO updatedAddress = addressService.updateAddress(id, request, addressId);
        return ResponseEntity.ok(updatedAddress);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }
}