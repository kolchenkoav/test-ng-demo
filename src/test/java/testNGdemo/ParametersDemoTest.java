package testNGdemo;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersDemoTest {

    @Test
    @Parameters("browser")
    public void testUI(String browser) {
        System.out.printf("Checking the test using a browser = %s \n", browser);
    }

    @Test
    @Parameters("port")
    public void testAPI(String port) {
        System.out.printf("Checking the test using a port = %s \n", port);
    }
}
