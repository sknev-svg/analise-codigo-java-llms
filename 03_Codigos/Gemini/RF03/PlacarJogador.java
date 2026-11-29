import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class PlacarJogador {
    private final List<Integer> pontuacoes;

    public PlacarJogador(List<Integer> pontuacoes) {
        Objects.requireNonNull(pontuacoes, "A lista de pontuacoes nao pode ser nula.");
        if (pontuacoes.isEmpty()) {
            throw new IllegalArgumentException("A lista de pontuacoes nao pode estar vazia.");
        }
        for (Integer p : pontuacoes) {
            if (p == null) {
                throw new IllegalArgumentException("A lista de pontuacoes nao pode conter elementos nulos.");
            }
        }
        this.pontuacoes = List.copyOf(pontuacoes);
    }

    public List<Integer> obterPontuacoesOriginais() {
        return pontuacoes;
    }

    public int obterMaisRecente() {
        return pontuacoes.get(pontuacoes.size() - 1);
    }

    public int obterMaiorPontuacao() {
        return Collections.max(pontuacoes);
    }

    public List<Integer> obterTresMaiores() {
        List<Integer> ordenadas = new ArrayList<>(pontuacoes);
        ordenadas.sort(Comparator.reverseOrder());
        int limite = Math.min(3, ordenadas.size());
        return Collections.unmodifiableList(ordenadas.subList(0, limite));
    }
}
