package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.Trip;

public interface TripRepo  extends JpaRepository<Trip,Long>{

}
