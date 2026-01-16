package Calculator;

public class Factorial {

    public long factorial(int n) {
        if (n < 0)
            System.out.println("Number must be non-negative");

        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}