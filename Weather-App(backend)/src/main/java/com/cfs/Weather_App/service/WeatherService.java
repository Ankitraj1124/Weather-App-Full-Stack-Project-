package com.cfs.Weather_App.service;

import com.cfs.Weather_App.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}") // we take values of api-key from property folder
                                 // this is considered to be good practice because if apikey or apiUrl value changes at any time
                                // then we don't need to make changes in our entire code , just change the things once in property folder
    private String apiKey;
    @Value("${weather.api.url}")// we take value of Url from property folder
    private String apiUrl;

    @Value("${weather.api.forecast.url}")// we take value of forecast Url from property folder
    private String apiForecastUrl;

    private RestTemplate template = new RestTemplate();// a class used to consume services/data from external api

   public String test() {
       return "good";
   }
   public WeatherResponce getData(String city) {//“This method will return the complete weather response as a Java object”
       String url = apiUrl + "?key=" + apiKey + "&q="+city; // complete url of external weather backend
        Root responce=template.getForObject(url, Root.class);//calls Api, gets JSON ,converts into java object as required by Root class,


       WeatherResponce weatherresponce=new WeatherResponce();
       String place=responce.getLocation().name; //  from external Api we are fetching name from location in json
       String region=responce.getLocation().region;
       String country=responce.getLocation().country;

       //setting fetched values from external api to our responce class object
       weatherresponce.setCity(place);
       weatherresponce.setRegion(region);
       weatherresponce.setCountry(country);

       String text=responce.getCurrent().getCondition().text;// calling text from condition which is under current in Json structure
       Double tem_c=responce.getCurrent().temp_c;// calling temperature from condition  in Json structure
       weatherresponce.setCondition(text);
       weatherresponce.setTemperature(tem_c);

       //now everything fetched from external api is set to weatherresponce object
       // now if we return this object it will return those data same as json
       return weatherresponce;
   }


   //for Forecast Data
    public WeatherForecastResponce getForecast(String city, int days) {

       WeatherResponce weatherresponce=getData(city);// we are directly calling getData method to get all features of WeatherResponce class

        WeatherForecastResponce weatherForecastResponce =new WeatherForecastResponce();
        weatherForecastResponce.setWeatherresponce(weatherresponce);// we are setting weather responce of Forecast taking value from WeatherResponce class

        List<DayTemp> dayList=new ArrayList<>();// to store temperature of all days

        String url = apiForecastUrl + "?key=" + apiKey + "&q="+city+"&days="+days;
        Root ForecastApiResponse=template.getForObject(url, Root.class);
        Forecast forecast=ForecastApiResponse.getForecast();// from Root class we call getForecast

        ArrayList<Forecastday> forecastday=forecast.getForecastday();// from Forecast class we call getForecastday
        // now we got list of all forecast days
        // now one by one we will call each day min_temp, avg_temp, max_temp etc
        for(Forecastday forecaste1:forecastday){
           DayTemp d=new DayTemp();

           d.setDate(forecaste1.getDate());// set date of each day from getting Date from external Api
            //by calling getDate method of Forecastday class which fetch object data from external Api
            d.setMin_temp(forecaste1.getDay().mintemp_f);
            d.setAvg_temp(forecaste1.getDay().avgtemp_f);
            d.setMax_temp(forecaste1.getDay().maxtemp_f);

            dayList.add(d);// added this updated day into forecastday ArrayList
        }
        weatherForecastResponce.setDayTemp(dayList);
        return weatherForecastResponce;

   }

}
