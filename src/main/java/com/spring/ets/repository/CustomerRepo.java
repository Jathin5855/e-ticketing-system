package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.Customer;

public interface CustomerRepo  extends JpaRepository<Customer,Long>{

}
