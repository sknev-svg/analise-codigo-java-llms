public final class VerificadorIsbn10 {
    private VerificadorIsbn10() {
    }

    public static boolean ehValido(String texto) {
        if (texto == null) {
            return false;
        }
        String s = texto.replace("-", "");
        if (s.length() != 10) {
            return false;
        }
        int soma = 0;
        for (int i = 0; i < 10; i++) {
            char c = s.charAt(i);
            int valor;
            if (c >= '0' && c <= '9') {
                valor = c - '0';
            } else if (i == 9 && c == 'X') {
                valor = 10;
            } else {
                return false;
            }
            soma += valor * (10 - i);
        }
        return soma % 11 == 0;
    }
}
