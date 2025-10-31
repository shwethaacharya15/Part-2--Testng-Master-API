package TESTNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

public class CalculatorLifecycleTest {

    Calculator calc;

    @BeforeClass
    public void beforeClass() {
        System.out.println(">>> Starting Calculator Test Suite <<<");
    }

    @AfterClass
    public void afterClass() {
        System.out.println(">>> Calculator Test Suite Finished <<<");
    }

    @BeforeMethod
    public void beforeMethod() {
        calc = new Calculator();
        System.out.println("New Calculator instance created.");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Test completed.\n");
    }

    @Test
    public void testAdd() {
        Assert.assertEquals(calc.add(10, 5), 15);
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(calc.multiply(3, 4), 12);
    }
}
