package testNGdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsTest {
    @Test
    public void testUnit() {
        String expected = "Hello";
        String actual = "Hello";

        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.println("Good values Unit test");
    }

    @Test(dependsOnMethods = "testUnit")
    public void testAPI() {
        String expected = "Hello";
        String actual = "Hello";

        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.println("Good values API test");
    }

    @Test(dependsOnMethods = "testAPI")
    public void testDB() {
        String expected = "Hello";
        String actual = "Hello";

        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.println("Good values DB test");
    }

    @Test(dependsOnMethods = {"testAPI", "testDB"}, alwaysRun = true)
    public void testUI() {
        String expected = "Hello";
        String actual = "Hello";

        Assert.assertEquals(actual, expected, "The values do not match");
        System.out.println("Good values UI test");
    }
}
