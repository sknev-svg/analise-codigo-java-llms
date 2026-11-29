import java.math.BigInteger;

public class DifferenceOfSquares {
    private final BigInteger n;

    public DifferenceOfSquares(long n) {
        if (n <= 0) {
            throw new IllegalArgumentException(
                    "Number must be positive");
        }

        this.n = BigInteger.valueOf(n);
    }

    public BigInteger squareOfSum() {
        BigInteger sum = n.multiply(n.add(BigInteger.ONE))
                .divide(BigInteger.TWO);

        return sum.pow(2);
    }

    public BigInteger sumOfSquares() {
        return n.multiply(n.add(BigInteger.ONE))
                .multiply(n.multiply(BigInteger.TWO)
                        .add(BigInteger.ONE))
                .divide(BigInteger.valueOf(6));
    }

    public BigInteger difference() {
        return squareOfSum().subtract(sumOfSquares());
    }
}
