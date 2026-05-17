package com.cfs.Weather_App.dto;


public class WeatherResponce {
    private String City;
    private String Region;
    private String Country;
    private String Condition;
    private Double Temperature;
 //above are the information we return to user as response.
    public WeatherResponce() {
    }

    public WeatherResponce(String city, String region, String country, String condition, Double temperature) {
        City = city;
        Region = region;
        Country = country;
        Condition = condition;
        Temperature = temperature;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getRegion() {
        return Region;
    }

    public void setRegion(String region) {
        Region = region;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public String getCondition() {
        return Condition;
    }

    public void setCondition(String condition) {
        Condition = condition;
    }

    public Double getTemperature() {
        return Temperature;
    }

    public void setTemperature(Double temperature) {
        Temperature = temperature;
    }
}

