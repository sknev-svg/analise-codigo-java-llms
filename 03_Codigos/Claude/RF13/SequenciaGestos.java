import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SequenciaGestos {
    private static final String[] GESTOS = {"wink", "double blink", "close your eyes", "jump"};

    private SequenciaGestos() {
    }

    public static List<String> gestos(int numero) {
        if (numero < 0 || numero > 31) {
            throw new IllegalArgumentException("O número deve estar entre 0 e 31.");
        }
        List<String> resultado = new ArrayList<>();
        for (int i = 0; i < GESTOS.length; i++) {
            if ((numero & (1 << i)) != 0) {
                resultado.add(GESTOS[i]);
            }
        }
        if ((numero & 16) != 0) {
            Collections.reverse(resultado);
        }
        return resultado;
    }
}
