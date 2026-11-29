public class ClassificadorTriangulo {
    private final double a;
    private final double b;
    private final double c;
    private final boolean valido;

    public ClassificadorTriangulo(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.valido = verificarValidade(a, b, c);
    }

    private boolean verificarValidade(double l1, double l2, double l3) {
        if (Double.isNaN(l1) || Double.isNaN(l2) || Double.isNaN(l3)
                || Double.isInfinite(l1) || Double.isInfinite(l2) || Double.isInfinite(l3)) {
            return false;
        }
        if (l1 <= 0 || l2 <= 0 || l3 <= 0) {
            return false;
        }
        return (l1 + l2 >= l3) && (l1 + l3 >= l2) && (l2 + l3 >= l1);
    }

    public boolean ehEquilatero() {
        return valido && (a == b) && (b == c);
    }

    public boolean ehIsosceles() {
        return valido && ((a == b) || (a == c) || (b == c));
    }

    public boolean ehEscaleno() {
        return valido && (a != b) && (a != c) && (b != c);
    }
}
