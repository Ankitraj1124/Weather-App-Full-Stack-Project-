package com.cfs.Weather_App.dto;

//Use: Main container (whole API response)
//Combines everything:
public class Root { //This is the class you use when converting API response → Java object
    public Location location;
    public Current current;
    public Forecast forecast;

    public Root() {
    }

    public Root(Location location, Current current, Forecast forecast) {
        this.location = location;
        this.current = current;
        this.forecast = forecast;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

    public Forecast getForecast() {
        return forecast;
    }

    public void setForecast(Forecast forecast) {
        this.forecast = forecast;
    }
}
