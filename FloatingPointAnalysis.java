import java.math.BigDecimal;

public class FloatingPointAnalysis {
    public static void main(String[] args) {

        // 1. 0.1 + 0.2 (17 decimal places)
        double result = 0.1 + 0.2;
        System.out.printf("0.1 + 0.2 (double): %.17f%n", result);

        // 2. Sum 0.1 one hundred times
        double sum = 0.0;
        for (int i = 0; i < 100; i++) {
            sum += 0.1;
        }
        System.out.printf("Sum of 0.1 added 100 times (double): %.17f%n", sum);

        // 3. Using BigDecimal
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        BigDecimal bigResult = a.add(b);

        System.out.println("0.1 + 0.2 (BigDecimal): " + bigResult);

        BigDecimal bigSum = BigDecimal.ZERO;
        for (int i = 0; i < 100; i++) {
            bigSum = bigSum.add(new BigDecimal("0.1"));
        }

        System.out.println("Sum of 0.1 added 100 times (BigDecimal): " + bigSum);
    }
}