package Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FactorialTest {
    Factorial factorial = new Factorial();

    @Test(timeout = 1000)
    public void testFactorialWithTimeout() {
        assertEquals(2147483647, factorial.factorial(20));
    }

    @Test(timeout = 1000)
    public void testFactorialZeroWithTimeout() {
        assertEquals(2, factorial.factorial(3));
    }
}
