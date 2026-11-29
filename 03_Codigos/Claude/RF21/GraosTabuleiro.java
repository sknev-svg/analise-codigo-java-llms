import java.math.BigInteger;

public final class GraosTabuleiro {
    private static final int CASAS = 64;

    private GraosTabuleiro() {
    }

    public static BigInteger graosNaCasa(int casa) {
        if (casa < 1 || casa > CASAS) {
            throw new IllegalArgumentException("A casa deve estar entre 1 e 64.");
        }
        return BigInteger.ONE.shiftLeft(casa - 1);
    }

    public static BigInteger total() {
        return BigInteger.ONE.shiftLeft(CASAS).subtract(BigInteger.ONE);
    }
}
