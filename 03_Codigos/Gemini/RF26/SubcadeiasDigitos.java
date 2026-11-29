import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class SubcadeiasDigitos {
    public List<String> extrairSubcadeias(String cadeia, int n) {
        Objects.requireNonNull(cadeia, "A cadeia de digitos nao pode ser nula.");
        if (cadeia.isEmpty()) {
            throw new IllegalArgumentException("A cadeia de digitos nao pode estar vazia.");
        }
        for (int i = 0; i < cadeia.length(); i++) {
            if (!Character.isDigit(cadeia.charAt(i))) {
                throw new IllegalArgumentException("A cadeia deve conter apenas digitos.");
            }
        }
        if (n <= 0 || n > cadeia.length()) {
            throw new IllegalArgumentException("O comprimento n deve estar entre 1 e o tamanho da cadeia.");
        }

        int total = cadeia.length() - n + 1;
        List<String> subcadeias = new ArrayList<>(total);
        for (int i = 0; i < total; i++) {
            subcadeias.add(cadeia.substring(i, i + n));
        }

        return Collections.unmodifiableList(subcadeias);
    }
}
