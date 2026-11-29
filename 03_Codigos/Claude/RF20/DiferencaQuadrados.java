import java.math.BigInteger;

public final class DiferencaQuadrados {
    private DiferencaQuadrados() {
    }

    private static void validar(long n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n deve ser positivo.");
        }
    }

    public static long quadradoDaSoma(long n) {
        validar(n);
        BigInteger bn = BigInteger.valueOf(n);
        BigInteger soma = bn.multiply(bn.add(BigInteger.ONE)).shiftRight(1);
        return soma.multiply(soma).longValueExact();
    }

    public static long somaDosQuadrados(long n) {
        validar(n);
        BigInteger bn = BigInteger.valueOf(n);
        return bn.multiply(bn.add(BigInteger.ONE))
                .multiply(bn.shiftLeft(1).add(BigInteger.ONE))
                .divide(BigInteger.valueOf(6))
                .longValueExact();
    }

    public static long diferenca(long n) {
        return Math.subtractExact(quadradoDaSoma(n), somaDosQuadrados(n));
    }
}
