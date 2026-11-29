public class PontuacaoDardos {
    public int calcularPontuacao(double x, double y) {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Coordenadas invalidas.");
        }

        double distancia = Math.hypot(x, y);
        if (distancia <= 1.0) {
            return 10;
        }
        if (distancia <= 5.0) {
            return 5;
        }
        if (distancia <= 10.0) {
            return 1;
        }
        return 0;
    }
}
