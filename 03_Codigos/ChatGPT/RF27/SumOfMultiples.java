public class SumOfMultiples {
    public long calculate(int[] factors, int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException(
                    "Negative limit");
        }

        for (int factor : factors) {
            if (factor < 0) {
                throw new IllegalArgumentException(
                        "Negative factor");
            }
        }

        long sum = 0;

        for (int number = 1; number < limit; number++) {
            for (int factor : factors) {
                if (factor != 0 && number % factor == 0) {
                    sum += number;
                    break;
                }
            }
        }

        return sum;
    }
}
