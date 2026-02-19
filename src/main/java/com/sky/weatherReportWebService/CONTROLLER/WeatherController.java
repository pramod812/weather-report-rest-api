package com.sky.weatherReportWebService.CONTROLLER;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sky.weatherReportWebService.DTO.Weather;
import com.sky.weatherReportWebService.SERVICE.WeatherService;

@RestController
@RequestMapping("/api")
public class WeatherController {

	@Autowired
	private WeatherService service;
	
	//create
	@PostMapping("/weather")
	public Weather storeWeatherReport(@RequestBody Weather weather) {
		return service.insertWeather(weather);
	}
	
	//get all 
	@GetMapping("/weather")
	public List<Weather> getAllWeather(){
		return service.getAllweather();
	}
	
	//get by id 
	@GetMapping("/weather/{id}")
	public Weather getWeatherById(@PathVariable int id) {
		return service.getWeatherById(id);
	}
	
	//update
	@PutMapping("/weather/{id}")
    public Weather updateWeather(@PathVariable int id, @RequestBody Weather weather) {
    	return service.updateWeather(id, weather);
}

    // DELETE
    @DeleteMapping("/weather/{id}")
    public String deleteWeather(@PathVariable int id) {
    	service.deleteWeather(id);
    	return "Weather deleted successfully";
}
}

  