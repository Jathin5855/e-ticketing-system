package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.Stops;

public interface StopRepo extends JpaRepository<Stops,Long>{

}
