package org.mavenexample.client;

import com.fasterxml.jackson.databind.JsonNode;
import org.mavenexample.forecast.Forecast;

import java.io.IOException;

public interface WeatherAPIClient {
    // must reference exceptions too!
    JsonNode getPoints(String lat, String lon) throws IOException;
    Forecast getForecast(String lat, String lon) throws IOException;
}
