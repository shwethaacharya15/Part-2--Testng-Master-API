package TESTNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        Assert.assertEquals(calc.add(2, 3), 5, "Addition failed");
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(calc.subtract(5, 3), 2, "Subtraction failed");
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(calc.multiply(2, 4), 8, "Multiplication failed");
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(calc.divide(10, 2), 5, "Division failed");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDivideByZero() {
        calc.divide(10, 0);
    }
}
