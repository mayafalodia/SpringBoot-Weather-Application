package org.mavenexample;

import org.mavenexample.forecast.Forecast;
import org.mavenexample.service.ForecastLookupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController // connecting to server, looks into this class and sees if class needs anything
public class Server {
    private final ForecastLookupService forecastLookupService;

    public Server(ForecastLookupService forecastLookupService) {
        this.forecastLookupService = forecastLookupService;
    }

    @GetMapping("/forecast")
    public Forecast forecast(@RequestParam(value = "userLocation") String userLocation) throws IOException {
        // split user input based on '-'
        String[] splitLocation = userLocation.split("_");

        Forecast forecast = forecastLookupService.locationToForecast(splitLocation);

        // return weather in json format
        return forecast;
    }
}
