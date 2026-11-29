public class SonsDivisibilidade {
    public String converter(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O numero deve ser um inteiro positivo.");
        }

        StringBuilder resultado = new StringBuilder();
        if (numero % 3 == 0) {
            resultado.append("Pling");
        }
        if (numero % 5 == 0) {
            resultado.append("Plang");
        }
        if (numero % 7 == 0) {
            resultado.append("Plong");
        }

        return resultado.isEmpty() ? Integer.toString(numero) : resultado.toString();
    }
}
