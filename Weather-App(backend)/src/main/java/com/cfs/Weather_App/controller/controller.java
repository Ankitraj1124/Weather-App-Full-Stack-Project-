package com.cfs.Weather_App.controller;

import com.cfs.Weather_App.dto.Root;
import com.cfs.Weather_App.dto.WeatherForecastResponce;
import com.cfs.Weather_App.dto.WeatherResponce;
import com.cfs.Weather_App.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class controller {

    @Autowired
    private WeatherService service;

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city){
           return service.test();
    }
    @GetMapping("/my/{city}")
    public WeatherResponce getWeather(@PathVariable String city){
        return service.getData(city);
    }
    @CrossOrigin(origins = "*")
    @GetMapping("/forecast")
    public WeatherForecastResponce getForecastData(@RequestParam int days  , @RequestParam String city){
        return service.getForecast(city,days);
    }

}
