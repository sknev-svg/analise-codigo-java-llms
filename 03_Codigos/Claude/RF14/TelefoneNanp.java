public final class TelefoneNanp {
    private TelefoneNanp() {
    }

    public static String normalizar(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Telefone nulo.");
        }
        String s = texto.strip();
        StringBuilder digitos = new StringBuilder();
        int inicio = 0;
        boolean prefixo = s.startsWith("+");
        if (prefixo) {
            if (s.length() < 2 || s.charAt(1) != '1') {
                throw new IllegalArgumentException("Prefixo internacional inválido.");
            }
            digitos.append('1');
            inicio = 2;
        }
        for (int i = inicio; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                digitos.append(c);
            } else if (c == ' ' || c == '.' || c == '-' || c == '(' || c == ')') {
                continue;
            } else {
                throw new IllegalArgumentException("Caractere inválido: " + c);
            }
        }
        if (prefixo && digitos.length() != 11) {
            throw new IllegalArgumentException("Comprimento inválido.");
        }
        if (digitos.length() == 11) {
            if (digitos.charAt(0) != '1') {
                throw new IllegalArgumentException("Código de país inválido.");
            }
            digitos.deleteCharAt(0);
        } else if (digitos.length() != 10) {
            throw new IllegalArgumentException("Comprimento inválido.");
        }
        if (digitos.charAt(0) < '2' || digitos.charAt(0) > '9') {
            throw new IllegalArgumentException("Código de área inválido.");
        }
        if (digitos.charAt(3) < '2' || digitos.charAt(3) > '9') {
            throw new IllegalArgumentException("Código de central inválido.");
        }
        return digitos.toString();
    }
}
