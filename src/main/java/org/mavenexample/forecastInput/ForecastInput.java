package org.mavenexample.forecastInput;

sealed public interface ForecastInput permits ZipCode, CityState {
}
