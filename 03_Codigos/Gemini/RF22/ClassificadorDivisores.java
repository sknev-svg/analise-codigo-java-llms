public class ClassificadorDivisores {
    public enum Classificacao {
        PERFEITO,
        ABUNDANTE,
        DEFICIENTE
    }

    public Classificacao classificar(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O numero deve ser um inteiro positivo.");
        }
        if (numero == 1) {
            return Classificacao.DEFICIENTE;
        }

        long somaDivisores = 1;
        int limite = (int) Math.sqrt(numero);
        for (int i = 2; i <= limite; i++) {
            if (numero % i == 0) {
                somaDivisores += i;
                int par = numero / i;
                if (par != i) {
                    somaDivisores += par;
                }
            }
        }

        if (somaDivisores == numero) {
            return Classificacao.PERFEITO;
        } else if (somaDivisores > numero) {
            return Classificacao.ABUNDANTE;
        } else {
            return Classificacao.DEFICIENTE;
        }
    }
}
