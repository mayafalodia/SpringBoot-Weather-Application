package testing;

import org.junit.jupiter.api.Test;
import org.mavenexample.client.WeatherAPIClientImpl;
import org.mavenexample.config.RestClientConfig;
import org.mavenexample.forecast.Forecast;
import org.mavenexample.service.ForecastLookupService;
import org.mavenexample.service.ForecastLookupServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = {ForecastLookupServiceImpl.class, WeatherAPIClientImpl.class, RestClientConfig.class})
public class ForecastLookupServiceTests {

    @Autowired
    private ForecastLookupService forecastLookupService;

    // @BeforeEach would be before each test do this... --> would i went to just set user location and string[] ?
    // ... @AfterEach would be something to do after each test

    @Test
    public void autowireSuccess() {
        // check forecast lookup service not null!
        assertNotNull(forecastLookupService);
    }

    // should I have null tests? combo tests? every single method?
    // is it okay that I am choosing diff zips and cities?

    @Test
    public void testGetResultWithZip() {

        // sample input
        String[] sampleArgs = new String[1];
        sampleArgs[0] = "98045";

        // mock behavior + perform tests
        String zip = ForecastLookupServiceImpl.getResult(sampleArgs).zipcode();

        // assertions
        assertNotNull(zip);
        assertNotNull(ForecastLookupServiceImpl.getResult(sampleArgs).location2()); // check location too!
        assertEquals(sampleArgs[0], zip, "Incorrect zipcode");
    }

    @Test
    public void testGetResultWithCityState() {
        String[] sampleArgs = new String[2];
        sampleArgs[0] = "Seattle,";
        sampleArgs[1] = "WA";

        // def more effecient way to do this in 1 call using result object --> refactor later

        String city = ForecastLookupServiceImpl.getResult(sampleArgs).city();
        String state = ForecastLookupServiceImpl.getResult(sampleArgs).state();
        String location = ForecastLookupServiceImpl.getResult(sampleArgs).location2();

        assertNotNull(city);
        assertNotNull(state);
        assertNotNull(location);

        assertEquals("Seattle", city, "Incorrect city");
        assertEquals("WA", state, "Incorrect state");

        // why is there a space after WA for actual???? trying to trim and it's not working
        assertEquals("Seattle, WA", location, "Incorrect location set");
    }

    @Test
    public void testFindLatLonWithZip() {
        // test: 98045 coords: "47.48276","-121.65678","North Bend","WA"
        String zip = "98045";
        String[] sampleLatLon = new String[2];
        sampleLatLon[0] = "47.4827";
        sampleLatLon[1] = "-121.6567";

        String[] latLon = ForecastLookupServiceImpl.findLatLon(zip, null, null);

        assertNotNull(latLon);
        assertEquals(sampleLatLon[0], latLon[0], "Incorrect latitude");
        assertEquals(sampleLatLon[1], latLon[1], "Incorrect longitude");
    }

    @Test
    public void testFindLatLonWithCityState() {
        // test: 98045 coords: "47.48276","-121.65678","North Bend","WA"
        String city = "North Bend";
        String state = "WA";
        String[] sampleLatLon = new String[2];
        sampleLatLon[0] = "47.4827";
        sampleLatLon[1] = "-121.6567";

        String[] latLon = ForecastLookupServiceImpl.findLatLon(null, city, state);

        assertNotNull(latLon);
        assertEquals(sampleLatLon[0], latLon[0], "Incorrect latitude");
        assertEquals(sampleLatLon[1], latLon[1], "Incorrect longitude");
    }

    @Test // hard to test because how do I have it equal the json data???
    public void testLocationToForecastWithZip() {
        // need to ensure exception is properly thrown --> should be separate test case method?
        String[] sampleUserLocation = new String[1];
        sampleUserLocation[0] = "98045";

        // add hash code and equals method to forecast?
        // maybe use mocks here

//        Forecast forecast = ; // do call
//        assertNotNull(forecast);
//        assertEquals(, forecast);

    }

    @Test // hard to test because how do I have it equal the json data???
    public void testLocationToForecastWithCityState() {
        // need to ensure exception is properly thrown
        String[] sampleUserLocation = new String[2];
        sampleUserLocation[0] = "Seattle,";
        sampleUserLocation[1] = "WA";

//        Forecast forecast = ; // do call
//
//        assertNotNull(forecast);
//        assertEquals();
    }

    // try catch for exception throwing --> does this actually work though??
    @Test
    public void testLocationToForecastException() {
        assertThrows(IOException.class, () -> {
            // some code here!
            // what causes an exception to be thrown?
        });
        // String[] sampleUserLocation = new String[2];
        // assertThrows("IOException", sampleUserLocation);
//        try {
//            throw new IOException("Invalid argument");
//        } catch (IOException e) {
//            assertEquals("Invalid argument", e.getMessage());
//        }
    }
}
