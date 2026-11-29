import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class DetectorIsograma {
    private DetectorIsograma() {
    }

    public static boolean ehIsograma(String texto) {
        Objects.requireNonNull(texto, "texto");
        Set<Character> vistas = new HashSet<>();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == ' ' || c == '-') {
                continue;
            }
            if (Character.isLetter(c)) {
                if (!vistas.add(Character.toLowerCase(c))) {
                    return false;
                }
            }
        }
        return true;
    }
}
