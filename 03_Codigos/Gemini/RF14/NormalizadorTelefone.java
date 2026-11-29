import java.util.Objects;

public class NormalizadorTelefone {
    public String normalizar(String entrada) {
        Objects.requireNonNull(entrada, "A entrada de telefone nao pode ser nula.");

        String texto = entrada.trim();
        if (texto.startsWith("+")) {
            texto = texto.substring(1);
        }

        StringBuilder digitos = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isDigit(c)) {
                digitos.append(c);
            } else if (c != ' ' && c != '.' && c != '-' && c != '(' && c != ')') {
                throw new IllegalArgumentException("Caractere invalido no numero de telefone: " + c);
            }
        }

        String apenasDigitos = digitos.toString();
        if (apenasDigitos.length() == 11) {
            if (apenasDigitos.charAt(0) != '1') {
                throw new IllegalArgumentException("Codigo de pais invalido para numero de 11 digitos.");
            }
            apenasDigitos = apenasDigitos.substring(1);
        } else if (apenasDigitos.length() != 10) {
            throw new IllegalArgumentException("Quantidade de digitos invalida: " + apenasDigitos.length());
        }

        char primeiro = apenasDigitos.charAt(0);
        char quarto = apenasDigitos.charAt(3);
        if (primeiro < '2' || primeiro > '9') {
            throw new IllegalArgumentException("Codigo de area deve iniciar com digito entre 2 e 9.");
        }
        if (quarto < '2' || quarto > '9') {
            throw new IllegalArgumentException("Codigo de troca deve iniciar com digito entre 2 e 9.");
        }

        return apenasDigitos;
    }
}
