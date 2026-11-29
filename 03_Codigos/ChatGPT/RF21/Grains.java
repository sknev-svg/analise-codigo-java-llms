import java.math.BigInteger;

public class Grains {
    public BigInteger grainsOnSquare(int square) {
        if (square < 1 || square > 64) {
            throw new IllegalArgumentException(
                    "Square must be between 1 and 64");
        }

        return BigInteger.ONE.shiftLeft(square - 1);
    }

    public BigInteger totalGrains() {
        return BigInteger.ONE.shiftLeft(64)
                .subtract(BigInteger.ONE);
    }
}
