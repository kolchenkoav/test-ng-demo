package testNGdemo;

import org.testng.Assert;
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
}
