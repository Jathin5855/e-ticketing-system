package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.ets.entity.Payment;
@Repository
public interface PaymentRepo extends JpaRepository<Payment,Long>{

}
