package TESTNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;

public class CalculatorDataProviderTest {

    Calculator calc = new Calculator();

    @DataProvider(name = "addData")
    public Object[][] provideAddData() {
        return new Object[][] {
            {2, 3, 5},
            {10, 5, 15},
            {7, 8, 15},
            {-2, 5, 3}
        };
    }

    @Test(dataProvider = "addData")
    public void testAddition(int a, int b, int expectedSum) {
        int result = calc.add(a, b);
        Assert.assertEquals(result, expectedSum, "Addition failed!");
        System.out.println(" Addition of " + a + " + " + b + " = " + result);
    }
}
