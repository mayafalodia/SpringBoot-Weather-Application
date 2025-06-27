package org.mavenexample.service;

import com.opencsv.CSVReader;
import org.mavenexample.client.WeatherAPIClientImpl;
import org.mavenexample.forecast.Forecast;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.IOException;

// Impl = implementation of interface (which is service)
@Service
public class ForecastLookupServiceImpl implements ForecastLookupService {
    private final WeatherAPIClientImpl weatherAPIClientImpl;

    public ForecastLookupServiceImpl(@Autowired WeatherAPIClientImpl weatherAPIClientImpl) {
        this.weatherAPIClientImpl = weatherAPIClientImpl;
    }

    public static Result getResult(String[] args) {
        String location = "";
        String zipcode = "";
        String city = "";
        String state = "";

        if (args.length == 1 && isZip(args[0])) {
            zipcode = args[0]; // maybe shouldn't have this
            location = zipcode;
        } else {
            for (String arg : args) {
                location += arg + " "; // use string builder? but when I tried to, it caused issues
            }

            int commaIndex = location.indexOf(',');
            if (commaIndex != -1) {
                city = location.substring(0, commaIndex).trim();
                state = location.substring(commaIndex + 1).trim();
            }
        }

        // dumb check but trim wasn't working

        if (location.charAt(location.length() - 1) == ' ') {
            location = location.substring(0, location.length() - 1);
        }

        return new Result(zipcode, city, state, location);
    }

    // Finds and returns the latitude and longitude of the given location. Calls on helper methods findZip and findCity
    // to find the location in the database and get the associated latitude and longitude. If there is no match, an
    // invalid location message is printed to the console.

    // Zipcode zipcode
    // CityState cityState
    // 
    public static String[] findLatLon(String zipcode, String city, String state) { // had args as a param
//        String longitude = "";
//        String latitude = "";

        String[] result = new String[2];

        if (isZip(zipcode)) {
            String[] coords = findZip(zipcode);
            if (coords == null) {
                System.out.println("Couldn't find zipcode.");
                return null; // or break?
            }

            // set lat and long
            String latitude = coords[0];
            result[0] = latitude;
            String longitude = coords[1];
            result[1] = longitude;

            System.out.println(latitude + ", " + longitude);
            return result;
        } else if (city != null && state != null) { // had args.length > 1
            // look up city, state (col 3 and 4)
            // finds first city, state listed (ex: if 3 renton, WA, finds the first one in csv file)
            String[] coords = findCity(city, state);
            if (coords == null) {
                System.out.println("Couldn't find " + city + ", " + state + ".");
                return null; // or break?
            }

            // set lat and long
            String latitude = coords[0];
            result[0] = latitude;
            String longitude = coords[1];
            result[1] = longitude;
            System.out.println("Latitude: " + latitude + ", " + "Longitude: " + longitude);
            return result;
        } else {
            System.out.println("The location entered is invalid or doesn't exist in our database. " +
                    "Please try another location by re-entering the command. If entering a zipcode, ensure it is 5 " +
                    "digits long. If entering a city and state, make sure it is in the format \"city, state.\"");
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

    // From the US Zips file, finds the data for the given zipcode and returns the latitude and longitude. If the
    // zipcode isn't found or if there is an error reading the file, corresponding messages are printed to the console.
    public static String[] findZip(String zipcode) {
        String csvFile = "/Users/maya.falodia/springbootMiniProject/SpringbootMiniProject/uszips.csv";
        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] labels = reader.readNext();
            if (labels == null) {
                System.out.println("CSV file is empty.");
                return null;
            }
            String[] result = new String[2];
            int columnIndex = 0; // because zipcode is first col, some way to customize for city vs zip
            String[] row;
            while ((row = reader.readNext()) != null) {
                if (row[columnIndex].equals(zipcode)) {
                    // find index of . and substring . to 4 places
                    result[0] = trimValue(row[1]);
                    result[1] = trimValue(row[2]);
                    return result;
                }
            }
            System.out.println("Zipcode " + zipcode + " not found.");
        } catch (IOException e) {
            System.err.println("Error reading file"); // check on this
        }
        return null;
    }

    // trims lat and lon coordinates to only have 4 digits after decimal
    private static String trimValue(String s) {
        int indexPeriod = s.indexOf(".");
        return s.substring(0, indexPeriod + 5);
    }

    // From the US Zips file, finds the data for the given city and state and returns the latitude and longitude. If
    // there are multiple locations with the same city and state, the data for the first location is used. If there is
    // an error reading the file or the city, state isn't found, corresponding messages are printed to the console.
    public static String[] findCity(String city, String state) {
        String csvFile = "/Users/maya.falodia/springbootMiniProject/SpringbootMiniProject/uszips.csv";
        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] labels = reader.readNext();
            if (labels == null) {
                System.out.println("CSV file is empty.");
                return null;
            }

            String[] result = new String[2];
            int cityIndex = 3;
            int stateIndex = 4;
            String[] row;
            while ((row = reader.readNext()) != null) {
                if (row[cityIndex].equalsIgnoreCase(city) && row[stateIndex].equalsIgnoreCase(state)) { //should I ignore case? y or n?
                    result[0] = trimValue(row[1]);
                    result[1] = trimValue(row[2]);
                    return result;
                }
            }
            System.out.println(city + ", " + state + " not found.");
        } catch (IOException e) {
            System.err.println("Error reading file"); // check on this
        }
        return null;
    }

    @Override
    public LatLonResult getLatLon(String[] userLocation) {
        Result result = getResult(userLocation);
        String[] coords = findLatLon(result.zipcode(), result.city(), result.state());
        LatLonResult latLonResult;
        if (coords[0] != null && coords[1] != null) {
            latLonResult = new LatLonResult(coords[0], coords[1], result.location2());
            return latLonResult;
        }
        return null;
    }

    // maybe do try catch?
    // sealed traits/interface?

    @Override
    public Forecast getForecast(String lat, String lon) throws IOException {
        return weatherAPIClientImpl.getForecast(lat, lon);
    }

    @Override
    public Forecast locationToForecast(String[] userLocation) throws IOException {
        // call getLatLon
        LatLonResult latLon = getLatLon(userLocation);

        // call getForecast
        Forecast forecast = getForecast(latLon.lat(), latLon.lon());

        // set location for json output
        forecast.setLocation(latLon.location());

        return forecast;
    }

    public record Result(String zipcode, String city, String state, String location2) {
    }
}
