package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.ets.entity.Booking;
@Repository
public interface BookingRepo extends JpaRepository<Booking,Long>{

}
