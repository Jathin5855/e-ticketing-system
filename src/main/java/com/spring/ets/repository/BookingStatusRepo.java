package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.BookingStatus;

public interface BookingStatusRepo  extends JpaRepository<BookingStatus,Long>{

}
