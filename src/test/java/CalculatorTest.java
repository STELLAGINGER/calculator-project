
        import org.testng.Assert;
        import org.testng.annotations.BeforeClass;
        import org.testng.annotations.DataProvider;
        import org.testng.annotations.Test;

        import static org.testng.Assert.*;

        public class CalculatorTest {

    private Calculator calculator;


    @BeforeClass
    public void setup() {
        calculator = new Calculator("Test Calculator");
    }

    @Test
    public void testAdd() {
        assertEquals(calculator.add(2,3),5);
    }
    @Test
    public void testSubtract() {
        assertEquals(calculator.subtract(5,3),2);
    }


    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][] {//2d
                {2, 3, 5},
                {-1, 1, 0},
                {0, 0, 0},
                {1.5, 2.5, 4.0}
        };
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDivideByZero() {
        calculator.divide(5,0);
    }

}

