package com.tcs.employees.Service;


import com.tcs.employees.DTO.AddressDTO;

import java.util.List;

public interface AddressService {
    AddressDTO createAddress(Long id,AddressDTO request);
    AddressDTO getAddressById(Long id);
    List<AddressDTO> getAllAddresses();
    AddressDTO updateAddress(Long id, AddressDTO request,Long addressId);
    void deleteAddress(Long id);
}
