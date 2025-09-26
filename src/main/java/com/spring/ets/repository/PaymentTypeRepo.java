package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.PaymentType;

public interface PaymentTypeRepo  extends JpaRepository<PaymentType , Long>{

}
