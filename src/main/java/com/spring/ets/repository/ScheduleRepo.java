package com.spring.ets.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.ets.entity.Schedule;

public interface ScheduleRepo  extends JpaRepository<Schedule,Long>{

}
