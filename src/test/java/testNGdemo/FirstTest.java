package testNGdemo;

import org.testng.annotations.Test;


public class FirstTest {

    @Test(description = "test first", enabled = true, priority = 1)
    public void testFirst() {
        System.out.println("Good testFirst");
    }

    @Test(priority = 0)
    public void testSecond() {
        System.out.println("Good testSecond");
    }
}
