package TESTNG;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CalculatorParametersTest {

    Calculator calc = new Calculator();

    @Test
    @Parameters({"num1", "num2", "expected"})
    public void testAdditionWithParams(int num1, int num2, int expected) {
        int result = calc.add(num1, num2);
        Assert.assertEquals(result, expected, "Addition failed!");
        System.out.println("Addition via XML params: " + num1 + " + " + num2 + " = " + result);
    }
}
