package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.BusService;

public interface ServiceRepo  extends JpaRepository<BusService,Long>{

}
