import java.util.List;

public final class SomaMultiplos {
    private SomaMultiplos() {
    }

    public static long somar(List<Integer> fatores, int limite) {
        if (fatores == null) {
            throw new IllegalArgumentException("Lista de fatores nula.");
        }
        int[] vetor = new int[fatores.size()];
        for (int i = 0; i < vetor.length; i++) {
            Integer f = fatores.get(i);
            if (f == null) {
                throw new IllegalArgumentException("Fator nulo.");
            }
            vetor[i] = f;
        }
        return somar(vetor, limite);
    }

    public static long somar(int[] fatores, int limite) {
        if (fatores == null) {
            throw new IllegalArgumentException("Lista de fatores nula.");
        }
        if (limite < 0) {
            throw new IllegalArgumentException("O limite não pode ser negativo.");
        }
        int validos = 0;
        for (int f : fatores) {
            if (f < 0) {
                throw new IllegalArgumentException("Fator negativo.");
            }
            if (f > 0) {
                validos++;
            }
        }
        int[] positivos = new int[validos];
        int k = 0;
        for (int f : fatores) {
            if (f > 0) {
                positivos[k++] = f;
            }
        }
        long soma = 0;
        for (int n = 1; n < limite; n++) {
            for (int f : positivos) {
                if (n % f == 0) {
                    soma += n;
                    break;
                }
            }
        }
        return soma;
    }
}
