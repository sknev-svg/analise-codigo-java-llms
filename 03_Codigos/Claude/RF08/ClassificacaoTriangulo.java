public final class ClassificacaoTriangulo {
    private ClassificacaoTriangulo() {
    }

    private static boolean valido(double a, double b, double c) {
        if (!Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c)) {
            return false;
        }
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        return a + b >= c && a + c >= b && b + c >= a;
    }

    public static boolean equilatero(double a, double b, double c) {
        return valido(a, b, c) && a == b && b == c;
    }

    public static boolean isosceles(double a, double b, double c) {
        return valido(a, b, c) && (a == b || b == c || a == c);
    }

    public static boolean escaleno(double a, double b, double c) {
        return valido(a, b, c) && a != b && b != c && a != c;
    }
}
