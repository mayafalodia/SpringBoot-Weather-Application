package org.mavenexample.forecastInput;

public class ForecastConversionUtil {
    public static ForecastInput convertUserLocationToInput(String[] userLocation) {
        if (userLocation.length == 1 && isZip(userLocation[0])) {
            return new ZipCode(userLocation[0]);
        } else if (userLocation.length >= 2) {
            // cityState
            String location = "";
            for (String word : userLocation) { // not sure what to do here
                location += word + " ";
            }

            int commaIndex = location.indexOf(',');
            String city = "";
            String state = "";
            if (commaIndex != -1) {
                city = location.substring(0, commaIndex).trim();
                state = location.substring(commaIndex + 1).trim();
            }

            return new CityState(city, state);
        } else {
            System.out.println("Either invalid location or location not in database.");
            return null;
        }
    }

    // Verifies if the location is a zipcode or not by ensuring it is 5 positive integers.
    public static boolean isZip(String location) {
        if (location == null) { // sanity check
            return false;
        }
        return (location.length() == 5 && location.matches("(?<!\\d)\\d{5}(?!\\d)")); // looked up this regex command (check on this)
    }
}
