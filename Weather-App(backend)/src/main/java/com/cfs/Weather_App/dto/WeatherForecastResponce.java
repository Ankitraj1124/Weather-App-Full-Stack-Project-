package com.cfs.Weather_App.dto;

import java.util.List;

public class WeatherForecastResponce {
    private WeatherResponce weatherresponce;
    private List<DayTemp> dayTemp;    // we can get multiple Days temperature

    public WeatherForecastResponce() {
    }

    public WeatherForecastResponce(WeatherResponce weatherresponce, List<DayTemp> dayTemp) {
        this.weatherresponce = weatherresponce;
        this.dayTemp = dayTemp;
    }

    public WeatherResponce getWeatherresponce() {
        return weatherresponce;
    }

    public void setWeatherresponce(WeatherResponce weatherresponce) {
        this.weatherresponce = weatherresponce;
    }

    public List<DayTemp> getDayTemp() {
        return dayTemp;
    }

    public void setDayTemp(List<DayTemp> dayTemp) {
        this.dayTemp = dayTemp;
    }
}
