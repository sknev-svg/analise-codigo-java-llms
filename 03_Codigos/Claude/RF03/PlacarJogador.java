import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class PlacarJogador {
    private final List<Integer> pontuacoes;

    public PlacarJogador(List<Integer> pontuacoes) {
        Objects.requireNonNull(pontuacoes, "pontuacoes");
        if (pontuacoes.isEmpty()) {
            throw new IllegalArgumentException("A lista de pontuações não pode ser vazia.");
        }
        this.pontuacoes = List.copyOf(pontuacoes);
    }

    public List<Integer> pontuacoes() {
        return pontuacoes;
    }

    public int maisRecente() {
        return pontuacoes.get(pontuacoes.size() - 1);
    }

    public int maior() {
        return Collections.max(pontuacoes);
    }

    public List<Integer> tresMaiores() {
        List<Integer> ordenada = new ArrayList<>(pontuacoes);
        ordenada.sort(Collections.reverseOrder());
        return new ArrayList<>(ordenada.subList(0, Math.min(3, ordenada.size())));
    }
}
