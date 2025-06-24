package org.mavenexample.service;

import org.mavenexample.forecast.Forecast;

import java.io.IOException;

// do I need to do an extension of the other interface?
public interface ForecastLookupService {
    record LatLonResult(String lat, String lon, String location) {
    }

    LatLonResult getLatLon(String[] userLocation);

    Forecast getForecast(String lat, String lon) throws IOException;

    Forecast locationToForecast(String[] userLocation) throws IOException;
}
