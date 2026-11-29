import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FatoracaoPrima {
    public List<Long> fatorar(long numero) {
        if (numero < 1) {
            throw new IllegalArgumentException("O numero deve ser um inteiro positivo.");
        }
        if (numero == 1) {
            return Collections.emptyList();
        }

        List<Long> fatores = new ArrayList<>();
        long restante = numero;

        while (restante % 2 == 0) {
            fatores.add(2L);
            restante /= 2;
        }

        for (long divisor = 3; divisor <= restante / divisor; divisor += 2) {
            while (restante % divisor == 0) {
                fatores.add(divisor);
                restante /= divisor;
            }
        }

        if (restante > 1) {
            fatores.add(restante);
        }

        return Collections.unmodifiableList(fatores);
    }
}
