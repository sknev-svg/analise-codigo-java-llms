public final class SonsDivisibilidade {
    private SonsDivisibilidade() {
    }

    public static String converter(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número deve ser positivo.");
        }
        StringBuilder sb = new StringBuilder();
        if (numero % 3 == 0) {
            sb.append("Pling");
        }
        if (numero % 5 == 0) {
            sb.append("Plang");
        }
        if (numero % 7 == 0) {
            sb.append("Plong");
        }
        return sb.length() == 0 ? Integer.toString(numero) : sb.toString();
    }
}
