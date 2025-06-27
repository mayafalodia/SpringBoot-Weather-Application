package org.mavenexample.forecastInput;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ForecastConversionUtilTest {

    @Test
    void convertUserLocationToInput() {
        ForecastInput input = ForecastConversionUtil.convertUserLocationToInput(new String[]{"98045"});
        assertNotNull(input);
        assertInstanceOf(ZipCode.class, input);
        ZipCode zipCode = (ZipCode) input;
        assertEquals("98045", zipCode.zipCode());

        ForecastInput cityStateInput = ForecastConversionUtil.convertUserLocationToInput(new String[]{"Seattle,", "WA"});
        assertNotNull(cityStateInput);
        assertInstanceOf(CityState.class, cityStateInput);
        CityState cityState = (CityState) cityStateInput;
        assertEquals("Seattle, WA", cityState.getCityStateLoc());
    }

    @Test
    void isZip() {
        assertTrue(ForecastConversionUtil.isZip("98045"));
        assertFalse(ForecastConversionUtil.isZip("1a234"));
    }
}