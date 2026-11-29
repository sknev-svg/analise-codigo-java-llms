public class VerificadorIsbn10 {
    public boolean ehValido(String isbn) {
        if (isbn == null) {
            return false;
        }

        String semHifens = isbn.replace("-", "");
        if (semHifens.length() != 10) {
            return false;
        }

        int soma = 0;
        for (int i = 0; i < 9; i++) {
            char c = semHifens.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
            int digito = c - '0';
            soma += digito * (10 - i);
        }

        char ultimo = semHifens.charAt(9);
        int valorUltimo;
        if (ultimo >= '0' && ultimo <= '9') {
            valorUltimo = ultimo - '0';
        } else if (ultimo == 'X') {
            valorUltimo = 10;
        } else {
            return false;
        }

        soma += valorUltimo;
        return soma % 11 == 0;
    }
}
