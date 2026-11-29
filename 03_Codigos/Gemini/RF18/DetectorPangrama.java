import java.util.Objects;

public class DetectorPangrama {
    private static final int MASCARA_ALFABETO_COMPLETO = (1 << 26) - 1;

    public boolean ehPangrama(String frase) {
        Objects.requireNonNull(frase, "A frase nao pode ser nula.");

        int letrasVistas = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                letrasVistas |= 1 << (c - 'A');
            } else if (c >= 'a' && c <= 'z') {
                letrasVistas |= 1 << (c - 'a');
            }
            if (letrasVistas == MASCARA_ALFABETO_COMPLETO) {
                return true;
            }
        }
        return false;
    }
}
