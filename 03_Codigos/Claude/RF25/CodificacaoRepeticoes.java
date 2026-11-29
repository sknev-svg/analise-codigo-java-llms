import java.util.Objects;

public final class CodificacaoRepeticoes {
    private CodificacaoRepeticoes() {
    }

    private static boolean ehDigito(char c) {
        return c >= '0' && c <= '9';
    }

    public static String codificar(String texto) {
        Objects.requireNonNull(texto, "texto");
        StringBuilder sb = new StringBuilder();
        int n = texto.length();
        int i = 0;
        while (i < n) {
            char c = texto.charAt(i);
            if (ehDigito(c)) {
                throw new IllegalArgumentException("Dígitos não são permitidos no texto a codificar.");
            }
            int j = i;
            while (j < n && texto.charAt(j) == c) {
                j++;
            }
            int contagem = j - i;
            if (contagem > 1) {
                sb.append(contagem);
            }
            sb.append(c);
            i = j;
        }
        return sb.toString();
    }

    public static String decodificar(String codificado) {
        Objects.requireNonNull(codificado, "codificado");
        StringBuilder sb = new StringBuilder();
        int n = codificado.length();
        int i = 0;
        while (i < n) {
            int inicio = i;
            while (i < n && ehDigito(codificado.charAt(i))) {
                i++;
            }
            int contagem = 1;
            if (i > inicio) {
                try {
                    contagem = Integer.parseInt(codificado.substring(inicio, i));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Contagem inválida.");
                }
                if (contagem <= 0) {
                    throw new IllegalArgumentException("Contagem inválida.");
                }
            }
            if (i >= n) {
                throw new IllegalArgumentException("Contagem sem caractere correspondente.");
            }
            char c = codificado.charAt(i++);
            sb.append(String.valueOf(c).repeat(contagem));
        }
        return sb.toString();
    }
}
