package com.tcs.employees.Repositry;

import com.tcs.employees.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepositry extends JpaRepository<Address, Long> {
}
