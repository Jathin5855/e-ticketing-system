package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.PaymentStatus;

public interface PaymentStatusRepo  extends JpaRepository <PaymentStatus,Long>{

}
