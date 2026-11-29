import java.math.BigInteger;

public class GraosTabuleiro {
    private static final int TOTAL_CASAS = 64;

    public BigInteger graosNaCasa(int casa) {
        if (casa < 1 || casa > TOTAL_CASAS) {
            throw new IllegalArgumentException("A casa deve estar entre 1 e 64.");
        }
        return BigInteger.ONE.shiftLeft(casa - 1);
    }

    public BigInteger totalNoTabuleiro() {
        return BigInteger.ONE.shiftLeft(TOTAL_CASAS).subtract(BigInteger.ONE);
    }
}
