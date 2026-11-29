import java.util.Objects;

public final class DetectorPangrama {
    private DetectorPangrama() {
    }

    public static boolean ehPangrama(String frase) {
        Objects.requireNonNull(frase, "frase");
        boolean[] vistas = new boolean[26];
        int total = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            int indice;
            if (c >= 'a' && c <= 'z') {
                indice = c - 'a';
            } else if (c >= 'A' && c <= 'Z') {
                indice = c - 'A';
            } else {
                continue;
            }
            if (!vistas[indice]) {
                vistas[indice] = true;
                total++;
                if (total == 26) {
                    return true;
                }
            }
        }
        return false;
    }
}
