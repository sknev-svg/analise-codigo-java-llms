public final class PontuacaoDardos {
    private PontuacaoDardos() {
    }

    public static int pontuar(double x, double y) {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Coordenadas inválidas.");
        }
        double d2 = x * x + y * y;
        if (d2 <= 1.0) {
            return 10;
        }
        if (d2 <= 25.0) {
            return 5;
        }
        if (d2 <= 100.0) {
            return 1;
        }
        return 0;
    }
}
