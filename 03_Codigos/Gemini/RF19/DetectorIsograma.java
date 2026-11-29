import java.util.Objects;

public class DetectorIsograma {
    public boolean ehIsograma(String texto) {
        Objects.requireNonNull(texto, "O texto nao pode ser nulo.");

        int letrasVistas = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == ' ' || c == '-') {
                continue;
            }
            int indice;
            if (c >= 'A' && c <= 'Z') {
                indice = c - 'A';
            } else if (c >= 'a' && c <= 'z') {
                indice = c - 'a';
            } else {
                throw new IllegalArgumentException("Caractere nao permitido no texto: " + c);
            }

            int bit = 1 << indice;
            if ((letrasVistas & bit) != 0) {
                return false;
            }
            letrasVistas |= bit;
        }
        return true;
    }
}
