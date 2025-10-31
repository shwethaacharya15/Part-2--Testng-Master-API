package TESTNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorGroupTest {

    Calculator calc = new Calculator();

    @Test(groups = {"Smoke"}, priority = 1)
    public void testAddition() {
        int result = calc.add(5, 5);
        Assert.assertEquals(result, 10);
        System.out.println(" testAddition passed [Smoke]");
    }

    @Test(groups = {"Regression"}, priority = 2)
    public void testSubtraction() {
        int result = calc.subtract(10, 3);
        Assert.assertEquals(result, 7);
        System.out.println(" testSubtraction passed [Regression]");
    }

    @Test(groups = {"Regression"}, dependsOnMethods = "testAddition", priority = 3)
    public void testMultiplication() {
        int result = calc.multiply(4, 3);
        Assert.assertEquals(result, 12);
        System.out.println(" testMultiplication passed [Depends on Addition]");
    }

    @Test(groups = {"Smoke"}, priority = 4)
    public void testDivision() {
        int result = calc.divide(12, 3);
        Assert.assertEquals(result, 4);
        System.out.println(" testDivision passed [Smoke]");
    }
}
