package com.sky.weatherReportWebService.SERVICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sky.weatherReportWebService.DTO.Weather;
import com.sky.weatherReportWebService.REPOSITORY.weatherRepository;
@Service
public class WeatherService {
	
	@Autowired
	private weatherRepository repository;
	
	//to insert weather object
	public Weather insertWeather(Weather weather) {
		return repository.save(weather);
	}
	
	//to get all
	public List<Weather>getAllweather(){
		return repository.findAll();
	}
	
	//get by id
	public Weather getWeatherById(int id) { 
		return repository.findById(id)
				.orElseThrow(() ->new RuntimeException("weatheer not found with id: "+id));
	}
	
	//update
	public Weather updateWeather(int id,Weather weatherDetails) {
		Weather weather = getWeatherById(id);
		
		weather.setDate(weatherDetails.getDate());
		weather.setCondition(weatherDetails.getCondition());
		weather.setTemperature(weatherDetails.getTemperature());
		
		return repository.save(weather);
	}
	
	//delete
	public void deleteWeather(int id) {
		Weather weather = getWeatherById(id);
		repository.delete(weather);
	}
}
