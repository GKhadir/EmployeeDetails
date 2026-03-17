package com.tcs.employees.ServiceImpl;
import com.tcs.employees.DTO.AddressDTO;
import com.tcs.employees.Entity.Address;
import com.tcs.employees.Entity.Employee;
import com.tcs.employees.Exception.EmployeeNotFoundException;
import com.tcs.employees.Repositry.AddressRepositry;
import com.tcs.employees.Repositry.EmployeeRepositry;
import com.tcs.employees.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class AddressServiceimple implements AddressService {

    @Autowired
    private AddressRepositry addressRepository;
    @Autowired
    private EmployeeRepositry employeeRepository;

    @Override
    public AddressDTO createAddress(Long id,AddressDTO addressRequestDto) {
        Address address = new Address();
        address.setStreet(addressRequestDto.getStreet());
        address.setCity(addressRequestDto.getCity());
        address.setState(addressRequestDto.getState());
        address.setPostalCode(addressRequestDto.getPostalCode());
        Address savedAddress = addressRepository.save(address);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employee.setAddress(savedAddress);
        employeeRepository.save(employee);
        return mapToAddressDTO(savedAddress);
    }

    @Override
    public AddressDTO getAddressById(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address with id " + id + " not found"));
        return  mapToAddressDTO(address);
    }

    @Override
    public List<AddressDTO> getAllAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(this::mapToAddressDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AddressDTO updateAddress(Long id, AddressDTO addressRequestDto,Long addressId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address with id " + id + " not found"));
        address.setStreet(addressRequestDto.getStreet());
        address.setCity(addressRequestDto.getCity());
        address.setState(addressRequestDto.getState());
        address.setPostalCode(addressRequestDto.getPostalCode());
        Address updatedAddress = addressRepository.save(address);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employee.setAddress(updatedAddress);
        employeeRepository.save(employee);
        return mapToAddressDTO(updatedAddress);
    }

    @Override
    public void deleteAddress(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address with id " + id + " not found"));
        addressRepository.delete(address);
    }

    private AddressDTO mapToAddressDTO(Address address) {
        if (address == null) return null;
        AddressDTO dto = new AddressDTO();
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPostalCode(address.getPostalCode());
        return dto;
    }

    private Address mapToAddress(AddressDTO dto) {
        if (dto == null) return null;
        Address address = new Address();
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        return address;
    }

}