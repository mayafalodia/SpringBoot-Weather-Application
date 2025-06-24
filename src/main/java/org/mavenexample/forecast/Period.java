package org.mavenexample.forecast;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Period {
    @JsonProperty("name")
    String name;

    @JsonProperty("temperature")
    int temperature;

    @JsonProperty("temperatureUnit")
    String temperatureUnit;

    @JsonProperty("detailedForecast")
    String detailedForecast;

    @Override
    public String toString() {
        return "Period " +
                "name ='" + name + '\'' +
                ", temperature =" + temperature +
                ", temperatureUnit ='" + temperatureUnit + '\'' +
                ", detailedForecast ='" + detailedForecast + '\'';
    }
}
