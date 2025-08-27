package testing;

import org.junit.jupiter.api.Test;
import org.mavenexample.client.WeatherAPIClientImpl;
import org.mavenexample.config.RestClientConfig;
import org.mavenexample.forecastInput.CityState;
import org.mavenexample.forecastInput.ForecastInput;
import org.mavenexample.forecastInput.ZipCode;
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

    @Test
    public void autowireSuccess() {
        // check forecast lookup service not null!
        assertNotNull(forecastLookupService);
    }

    @Test
    public void testGetResultWithZip() {

        // sample input
        String[] sampleArgs = new String[1];
        sampleArgs[0] = "98045";

        // mock behavior + perform tests
        String zip = ((ZipCode) (ForecastLookupServiceImpl.getResult(sampleArgs))).zipCode();

        // assertions
        assertNotNull(zip);
        assertEquals(sampleArgs[0], zip, "Incorrect zipcode");
    }

    @Test
    public void testGetResultWithCityState() {
        String[] sampleArgs = new String[2];
        sampleArgs[0] = "Seattle,";
        sampleArgs[1] = "WA";

        String city = ((CityState) ForecastLookupServiceImpl.getResult(sampleArgs)).city();
        String state = ((CityState) ForecastLookupServiceImpl.getResult(sampleArgs)).state();
        String location = ((CityState) ForecastLookupServiceImpl.getResult(sampleArgs)).getCityStateLoc();

        assertNotNull(city);
        assertNotNull(state);
        assertNotNull(location);

        assertEquals("Seattle", city, "Incorrect city");
        assertEquals("WA", state, "Incorrect state");

        assertEquals("Seattle, WA", location, "Incorrect location set");
    }

    @Test
    public void testFindLatLonWithZip() {
        // test: 98045 coords: "47.48276","-121.65678","North Bend","WA"
        String[] userLocation = new String[]{"98045"};
        ForecastInput input = ForecastLookupServiceImpl.getResult(userLocation);

        String[] sampleLatLon = new String[2];
        sampleLatLon[0] = "47.4827";
        sampleLatLon[1] = "-121.6567";

        String[] latLon = ForecastLookupServiceImpl.findLatLon(input);

        assertNotNull(latLon);
        assertEquals(sampleLatLon[0], latLon[0], "Incorrect latitude");
        assertEquals(sampleLatLon[1], latLon[1], "Incorrect longitude");
    }

    @Test
    public void testFindLatLonWithCityState() {
        // test: 98045 coords: "47.48276","-121.65678","North Bend","WA"
        String[] userLocation = new String[]{"North", "Bend,", "WA"};

        String[] sampleLatLon = new String[2];
        sampleLatLon[0] = "47.4827";
        sampleLatLon[1] = "-121.6567";

        ForecastInput input = ForecastLookupServiceImpl.getResult(userLocation);
        String[] latLon = ForecastLookupServiceImpl.findLatLon(input);

        assertNotNull(latLon);
        assertEquals(sampleLatLon[0], latLon[0], "Incorrect latitude");
        assertEquals(sampleLatLon[1], latLon[1], "Incorrect longitude");
    }

    @Test // hard to test because how do I have it equal the json data???
    public void testLocationToForecastWithZip() {
        // need to ensure exception is properly thrown --> should be separate test case method?
        String[] userLocation = new String[]{"98045"};

//        ForecastLookupService.LatLonResult latLon = ForecastLookupServiceImpl.getLatLon(userLocation);
//        Forecast forecast =
        // add hash code and equals method to forecast?
        // maybe use mocks here
    }

    @Test // hard to test because how do I have it equal the json data???
    public void testLocationToForecastWithCityState() {
        // need to ensure exception is properly thrown
        String[] sampleUserLocation = new String[]{"Seattle,", "WA"};
    }

//    @Test
//    public void testLocationToForecastException() {
//        assertThrows(IOException.class, () -> {
//            // some code here!
//            // what causes an exception to be thrown?
//        });
//    }
}
