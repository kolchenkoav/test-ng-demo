package testNGdemo;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AssertsDemoTest {

    @Test
    public void PositiveTest() {
        String expected = "Hello";
        String actual = "Hello";

        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.println("Good values Positive test");
    }

    @Test
    public void NegativeTest() {
        String expected = "Hello";
        String actual = "Hi";

        Assert.assertNotEquals(actual, expected, "The values do not match");
        System.out.println("Good values Negative test");
    }

    @DataProvider(name = "valuesProvider")
    public Object[][] valuesProvider() {
        return new Object[][]{
                {"Hello", "Hello"},
                {"TestNG", "TestNG"},
                {"Rest Assured", "Rest Assured"}
        };
    }

    @Test(dataProvider = "valuesProvider")
    public void testValuesFromProvider(String expected, String actual) {
        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.printf("Good values from DataProvider: %s%n", actual);
    }

    @DataProvider(name = "negativeValuesProvider")
    public Object[][] negativeValuesProvider() {
        return new Object[][]{
                {"Hello", "Hi"},
                {"200", "404"},
                {"chrome", "firefox"}
        };
    }

    @Test(dataProvider = "negativeValuesProvider")
    public void testNegativeValuesFromProvider(String expected, String actual) {
        Assert.assertNotEquals(actual, expected, "The values must not match");
        System.out.printf("Good negative values from DataProvider: %s != %s%n", actual, expected);
    }
}
