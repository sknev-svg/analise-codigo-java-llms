public class DiferencaQuadrados {
    public long quadradoDaSoma(int n) {
        validarEntrada(n);
        long soma = (long) n * (n + 1) / 2;
        return Math.multiplyExact(soma, soma);
    }

    public long somaDosQuadrados(int n) {
        validarEntrada(n);
        long nLongo = n;
        return nLongo * (nLongo + 1) * (2 * nLongo + 1) / 6;
    }

    public long diferenca(int n) {
        return Math.subtractExact(quadradoDaSoma(n), somaDosQuadrados(n));
    }

    private void validarEntrada(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("O valor de n deve ser um inteiro positivo.");
        }
    }
}
