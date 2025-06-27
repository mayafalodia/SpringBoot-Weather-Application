package org.mavenexample.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.mavenexample.forecast.Forecast;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.io.IOException;

@Component // tells Spring Framework to create weather API
public class WeatherAPIClientImpl implements WeatherAPIClient {
    private final RestClient restClient;

    public WeatherAPIClientImpl(RestClient restClient) { // had .Builder and it worked
        this.restClient = restClient;
//        this.restClient = restClient.baseUrl("https://api.weather.gov").build();
    }

    // first API call that uses the latitude and longitude for a given location
    public JsonNode getPoints(String lat, String lon) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String response =  this.restClient.get().uri("/points/{latitude},{longitude}", lat,
                lon).retrieve().body(String.class); // took out the backslash
        return objectMapper.readTree(response.getBytes());
    }

    // second api call that uses the result of the first api call. Returns the forecast as a string.
    public Forecast getForecast(String lat, String lon) throws IOException {
        JsonNode firstApi = getPoints(lat, lon);
        JsonNode properties = firstApi.get("properties");
        String forecast = properties.get("forecast").asText();

        return this.restClient.get().uri(forecast).retrieve().body(Forecast.class);
    }
}
