import java.util.ArrayList;
import java.util.List;

public final class SubcadeiasDigitos {
    private SubcadeiasDigitos() {
    }

    public static List<String> subcadeias(String digitos, int n) {
        if (digitos == null || digitos.isEmpty()) {
            throw new IllegalArgumentException("A cadeia não pode ser vazia.");
        }
        if (n <= 0) {
            throw new IllegalArgumentException("O comprimento deve ser positivo.");
        }
        if (n > digitos.length()) {
            throw new IllegalArgumentException("O comprimento excede o tamanho da cadeia.");
        }
        List<String> resultado = new ArrayList<>();
        for (int i = 0; i + n <= digitos.length(); i++) {
            resultado.add(digitos.substring(i, i + n));
        }
        return resultado;
    }
}
