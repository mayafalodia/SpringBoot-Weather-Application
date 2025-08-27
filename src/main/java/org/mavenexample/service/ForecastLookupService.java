package org.mavenexample.service;

import org.mavenexample.forecast.Forecast;

import java.io.IOException;

public interface ForecastLookupService {
    record LatLonResult(String lat, String lon, String location) {
    }

    LatLonResult getLatLon(String[] userLocation);

    Forecast getForecast(String lat, String lon) throws IOException;

    Forecast locationToForecast(String[] userLocation) throws IOException;
}
