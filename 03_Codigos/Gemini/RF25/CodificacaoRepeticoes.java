import java.util.Objects;

public class CodificacaoRepeticoes {
    public String codificar(String texto) {
        Objects.requireNonNull(texto, "O texto para codificacao nao pode ser nulo.");
        if (texto.isEmpty()) {
            return "";
        }

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!ehCaractereValido(c)) {
                throw new IllegalArgumentException("Caractere invalido para codificacao: " + c);
            }
        }

        StringBuilder resultado = new StringBuilder();
        int i = 0;
        while (i < texto.length()) {
            char atual = texto.charAt(i);
            int contagem = 1;
            while (i + contagem < texto.length() && texto.charAt(i + contagem) == atual) {
                contagem++;
            }
            if (contagem > 1) {
                resultado.append(contagem);
            }
            resultado.append(atual);
            i += contagem;
        }

        return resultado.toString();
    }

    public String decodificar(String textoCodificado) {
        Objects.requireNonNull(textoCodificado, "O texto para decodificacao nao pode ser nulo.");
        if (textoCodificado.isEmpty()) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();
        int contagem = 0;
        boolean lendoNumero = false;

        for (int i = 0; i < textoCodificado.length(); i++) {
            char c = textoCodificado.charAt(i);
            if (c >= '0' && c <= '9') {
                contagem = contagem * 10 + (c - '0');
                lendoNumero = true;
            } else if (ehCaractereValido(c)) {
                int repeticoes = lendoNumero ? contagem : 1;
                if (lendoNumero && repeticoes <= 0) {
                    throw new IllegalArgumentException("Contagem invalida no texto codificado.");
                }
                for (int r = 0; r < repeticoes; r++) {
                    resultado.append(c);
                }
                contagem = 0;
                lendoNumero = false;
            } else {
                throw new IllegalArgumentException("Caractere invalido no texto codificado: " + c);
            }
        }

        if (lendoNumero) {
            throw new IllegalArgumentException("Texto codificado termina com numero sem caractere correspondente.");
        }

        return resultado.toString();
    }

    private boolean ehCaractereValido(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || c == ' ';
    }
}
