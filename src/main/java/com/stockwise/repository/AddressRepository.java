package com.stockwise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stockwise.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}
