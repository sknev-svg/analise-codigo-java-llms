import java.util.Objects;

public class Relogio24Horas implements Comparable<Relogio24Horas> {
    private static final int MINUTOS_POR_HORA = 60;
    private static final int MINUTOS_POR_DIA = 24 * MINUTOS_POR_HORA;

    private final int totalMinutos;

    public Relogio24Horas(int horas, int minutos) {
        int bruto = horas * MINUTOS_POR_HORA + minutos;
        this.totalMinutos = Math.floorMod(bruto, MINUTOS_POR_DIA);
    }

    public Relogio24Horas adicionarMinutos(int minutos) {
        return new Relogio24Horas(0, this.totalMinutos + minutos);
    }

    public Relogio24Horas subtrairMinutos(int minutos) {
        return new Relogio24Horas(0, this.totalMinutos - minutos);
    }

    public int getHoras() {
        return totalMinutos / MINUTOS_POR_HORA;
    }

    public int getMinutos() {
        return totalMinutos % MINUTOS_POR_HORA;
    }

    @Override
    public int compareTo(Relogio24Horas outro) {
        Objects.requireNonNull(outro, "Relogio para comparacao nao pode ser nulo.");
        return Integer.compare(this.totalMinutos, outro.totalMinutos);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Relogio24Horas outro)) {
            return false;
        }
        return this.totalMinutos == outro.totalMinutos;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(totalMinutos);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", getHoras(), getMinutos());
    }
}
