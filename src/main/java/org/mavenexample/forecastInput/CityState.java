package org.mavenexample.forecastInput;

// data class
public record CityState(String city, String state) implements ForecastInput {
    public String getCityStateLoc() {
        return this.city + ", " + this.state;
    }
}
