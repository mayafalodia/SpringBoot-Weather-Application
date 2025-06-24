package org.mavenexample.forecast;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true) // only care about things from json that period object has
public class Forecast {
    // annotations on field, helps program know dealing with Properties object
    @JsonProperty("properties")
    Properties properties;

    private String location;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Forecast: " +
                "periods = " + properties.getPeriods();
    }

    // saying getter and setter never used?

    // getter method
    public List<Period> getPeriods() {
        return properties.getPeriods();
    }

    // create public class called properties, only cares about periods field
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Properties {
        @JsonProperty("periods")
        List<Period> periods;

        public List<Period> getPeriods() {
            return periods;
        }

        public void setPeriods(List<Period> periods) {
            this.periods = periods;
        }
    }
}
