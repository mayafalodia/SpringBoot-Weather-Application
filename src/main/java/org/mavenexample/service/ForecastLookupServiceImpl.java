package org.mavenexample.service;

import com.opencsv.CSVReader;
import org.mavenexample.client.WeatherAPIClientImpl;
import org.mavenexample.forecast.Forecast;
import org.mavenexample.forecastInput.CityState;
import org.mavenexample.forecastInput.ForecastConversionUtil;
import org.mavenexample.forecastInput.ForecastInput;
import org.mavenexample.forecastInput.ZipCode;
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

    public static ForecastInput getResult(String[] args) {
        return ForecastConversionUtil.convertUserLocationToInput(args);
    }

    // Finds and returns the latitude and longitude of the given location. Calls on helper methods findZip and findCity
    // to find the location in the database and get the associated latitude and longitude. If there is no match, an
    // invalid location message is printed to the console.

    //use types here! switch statement
    public static String[] findLatLon(ForecastInput input) { // had args as a param
        String[] result = new String[2];

        // what should the switch input be?
        if (input instanceof ZipCode) {
            ZipCode zip = (ZipCode) input;
            String[] coords = findZip(zip.zipCode());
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
        } else if (input instanceof CityState) {
            CityState cityState = (CityState) input;
            String[] coords = findCity(cityState.city(), cityState.state());
            if (coords == null) {
                System.out.println("Couldn't find " + cityState.getCityStateLoc() + ".");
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
            return result;
        }
    }

//    public static String[] findLatLon2(ForecastInput input) { // had args as a param
    ////        String longitude = "";
    ////        String latitude = "";
//
//        String[] result = new String[2];
//
//        // what should the switch input be?
//        switch(input) {
//            // say not supported by Java 17?
//            case ZipCode zip:
//                String[] coords1 = findZip(zip.zipCode());
//                if (coords1 == null) {
//                    System.out.println("Couldn't find zipcode.");
//                    return null; // or break?
//                }
//
//                // set lat and long
//                String latitude1 = coords1[0];
//                result[0] = latitude1;
//                String longitude2 = coords1[1];
//                result[1] = longitude2;
//
//                System.out.println(latitude1 + ", " + longitude2);
//                return result;
//                // break;
//            case CityState cityState:
//                String[] coords2 = findCity(cityState.city(), cityState.state());
//                if (coords2 == null) {
//                    System.out.println("Couldn't find " + cityState.getCityStateLoc() + ".");
//                    return null; // or break?
//                }
//
//                // set lat and long
//                String latitude = coords2[0];
//                result[0] = latitude;
//                String longitude = coords2[1];
//                result[1] = longitude;
//                System.out.println("Latitude: " + latitude + ", " + "Longitude: " + longitude);
//                return result;
//            default:
//                System.out.println("The location entered is invalid or doesn't exist in our database. " +
//                        "Please try another location by re-entering the command. If entering a zipcode, ensure it is 5 " +
//                        "digits long. If entering a city and state, make sure it is in the format \"city, state.\"");
//                break;
//        }
//        return result;
//    }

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
        ForecastInput location = getResult(userLocation);
        String[] coords = findLatLon(location);
        LatLonResult latLonResult;
        if (coords[0] != null && coords[1] != null) {
            if (location instanceof ZipCode) {
                return new LatLonResult(coords[0], coords[1], ((ZipCode) location).zipCode());
            } else if (location instanceof CityState) {
                return new LatLonResult(coords[0], coords[1], ((CityState) location).getCityStateLoc());
            }
        }
        return null;
    }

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
}