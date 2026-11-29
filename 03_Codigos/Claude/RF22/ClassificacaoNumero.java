public final class ClassificacaoNumero {
    public enum Classificacao { PERFEITO, ABUNDANTE, DEFICIENTE }

    private ClassificacaoNumero() {
    }

    public static Classificacao classificar(long numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número deve ser positivo.");
        }
        long soma = 0;
        if (numero > 1) {
            soma = 1;
            for (long i = 2; i <= numero / i; i++) {
                if (numero % i == 0) {
                    soma += i;
                    long par = numero / i;
                    if (par != i) {
                        soma += par;
                    }
                }
            }
        }
        if (soma == numero) {
            return Classificacao.PERFEITO;
        }
        return soma > numero ? Classificacao.ABUNDANTE : Classificacao.DEFICIENTE;
    }
}
