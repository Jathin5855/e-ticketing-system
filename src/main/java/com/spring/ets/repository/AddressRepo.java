package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.ets.entity.Address;

@Repository
public interface AddressRepo extends JpaRepository<Address,Long> {
	
}
