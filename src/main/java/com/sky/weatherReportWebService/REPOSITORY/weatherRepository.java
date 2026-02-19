package com.sky.weatherReportWebService.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sky.weatherReportWebService.DTO.Weather;
@Repository
public interface weatherRepository extends JpaRepository<Weather, Integer>
{
//all inherited methods are present here
	
}
