public class PerfectNumbers {
    public enum Classification {
        PERFECT, ABUNDANT, DEFICIENT
    }

    public Classification classify(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException(
                    "Number must be positive");
        }

        if (number == 1) {
            return Classification.DEFICIENT;
        }

        long sum = 1;

        for (int divisor = 2;
             divisor <= number / divisor;
             divisor++) {

            if (number % divisor == 0) {
                sum += divisor;

                int pairedDivisor = number / divisor;

                if (pairedDivisor != divisor) {
                    sum += pairedDivisor;
                }
            }
        }

        if (sum == number) {
            return Classification.PERFECT;
        }

        if (sum > number) {
            return Classification.ABUNDANT;
        }

        return Classification.DEFICIENT;
    }
}
