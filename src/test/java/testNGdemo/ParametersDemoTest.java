package testNGdemo;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersDemoTest {

    @Test
    @Parameters("browser")
    public void testUI(@Optional("chrome") String browser) {
        System.out.printf("Checking the test using a browser = %s \n", browser);
    }

    @Test
    @Parameters("port")
    public void testAPI(@Optional("8080") String port) {
        System.out.printf("Checking the test using a port = %s \n", port);
    }
}
