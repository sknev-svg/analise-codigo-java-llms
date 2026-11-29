import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class SomaMultiplosDistintos {
    public long somarMultiplos(List<Integer> fatores, int limite) {
        Objects.requireNonNull(fatores, "A lista de fatores nao pode ser nula.");
        if (limite < 0) {
            throw new IllegalArgumentException("O limite superior nao pode ser negativo.");
        }

        Set<Integer> fatoresPositivos = new HashSet<>();
        for (Integer fator : fatores) {
            Objects.requireNonNull(fator, "Fator nulo nao permitido.");
            if (fator < 0) {
                throw new IllegalArgumentException("Os fatores nao podem ser negativos.");
            }
            if (fator > 0 && fator < limite) {
                fatoresPositivos.add(fator);
            }
        }

        if (limite <= 1 || fatoresPositivos.isEmpty()) {
            return 0L;
        }

        long soma = 0L;
        for (int i = 1; i < limite; i++) {
            for (int fator : fatoresPositivos) {
                if (i % fator == 0) {
                    soma += i;
                    break;
                }
            }
        }
        return soma;
    }
}
