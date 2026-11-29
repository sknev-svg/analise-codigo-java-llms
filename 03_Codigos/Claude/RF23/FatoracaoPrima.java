import java.util.ArrayList;
import java.util.List;

public final class FatoracaoPrima {
    private FatoracaoPrima() {
    }

    public static List<Long> fatores(long numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número deve ser positivo.");
        }
        List<Long> resultado = new ArrayList<>();
        long restante = numero;
        for (long p = 2; p <= restante / p; p++) {
            while (restante % p == 0) {
                resultado.add(p);
                restante /= p;
            }
        }
        if (restante > 1) {
            resultado.add(restante);
        }
        return resultado;
    }
}
