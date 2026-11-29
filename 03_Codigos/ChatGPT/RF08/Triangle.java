public class Triangle {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private boolean isValid() {
        return Double.isFinite(a)
                && Double.isFinite(b)
                && Double.isFinite(c)
                && a > 0 && b > 0 && c > 0
                && a + b >= c
                && a + c >= b
                && b + c >= a;
    }

    public boolean isEquilateral() {
        return isValid() && a == b && b == c;
    }

    public boolean isIsosceles() {
        return isValid() && (a == b || a == c || b == c);
    }

    public boolean isScalene() {
        return isValid() && a != b && a != c && b != c;
    }
}
