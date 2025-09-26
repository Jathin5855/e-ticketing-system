package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.ServiceType;

public interface ServiceTypeRepo  extends JpaRepository<ServiceType,Long>{

}
