public final class Relogio24h implements Comparable<Relogio24h> {
    private static final int MINUTOS_POR_DIA = 24 * 60;
    private final int minutosDoDia;

    public Relogio24h(int horas, int minutos) {
        this.minutosDoDia = normalizar((long) horas * 60L + minutos);
    }

    private static int normalizar(long total) {
        return (int) Math.floorMod(total, (long) MINUTOS_POR_DIA);
    }

    public Relogio24h somar(int minutos) {
        return new Relogio24h(0, normalizar((long) minutosDoDia + minutos));
    }

    public Relogio24h subtrair(int minutos) {
        return new Relogio24h(0, normalizar((long) minutosDoDia - minutos));
    }

    public int getHoras() {
        return minutosDoDia / 60;
    }

    public int getMinutos() {
        return minutosDoDia % 60;
    }

    @Override
    public int compareTo(Relogio24h outro) {
        return Integer.compare(this.minutosDoDia, outro.minutosDoDia);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Relogio24h)) return false;
        return minutosDoDia == ((Relogio24h) o).minutosDoDia;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(minutosDoDia);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", getHoras(), getMinutos());
    }
}
