import java.util.ArrayList;
import java.util.List;

public class PrimeFactors {
    public List<Long> calculate(long number) {
        if (number <= 0) {
            throw new IllegalArgumentException(
                    "Number must be positive");
        }

        List<Long> factors = new ArrayList<>();

        while (number % 2 == 0) {
            factors.add(2L);
            number /= 2;
        }

        for (long divisor = 3;
             divisor <= number / divisor;
             divisor += 2) {

            while (number % divisor == 0) {
                factors.add(divisor);
                number /= divisor;
            }
        }

        if (number > 1) {
            factors.add(number);
        }

        return factors;
    }
}
