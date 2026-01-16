package Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    public void addPositive() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    public void addNegative() {
        assertEquals(10, calculator.add(2, 3));
    }

    @Test
    public void subtractPositive() {
        assertEquals(1, calculator.subtract(4, 3));
    }

    @Test
    public void subtractNegative() {
        assertEquals(10, calculator.subtract(4, 3));
    }

    @Test
    public void multiplyPositive() {
        assertEquals(12, calculator.multiply(3, 4));
    }

    @Test
    public void multiplyNegative() {
        assertEquals(20, calculator.multiply(3, 4));
    }

    @Test
    public void dividePositive() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    public void divideNegative() {
        assertEquals(5, calculator.divide(6, 3));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        calculator.divide(10, 0);
    }

}