import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class ConsultaAlergias {
    public enum Alergeno {
        OVOS("ovos", 1),
        AMENDOIM("amendoim", 2),
        FRUTOS_DO_MAR("frutos do mar", 4),
        MORANGO("morango", 8),
        TOMATE("tomate", 16),
        CHOCOLATE("chocolate", 32),
        POLEN("pólen", 64),
        GATOS("gatos", 128);

        private final String nome;
        private final int valor;

        Alergeno(String nome, int valor) {
            this.nome = nome;
            this.valor = valor;
        }

        public String getNome() {
            return nome;
        }

        public int getValor() {
            return valor;
        }
    }

    private final int pontuacao;

    public ConsultaAlergias(int pontuacao) {
        if (pontuacao < 0) {
            throw new IllegalArgumentException("A pontuacao nao pode ser negativa.");
        }
        this.pontuacao = pontuacao;
    }

    public boolean ehAlergicoA(Alergeno alergeno) {
        Objects.requireNonNull(alergeno, "O alergeno nao pode ser nulo.");
        return (pontuacao & alergeno.getValor()) != 0;
    }

    public boolean ehAlergicoA(String nomeAlergeno) {
        Objects.requireNonNull(nomeAlergeno, "O nome do alergeno nao pode ser nulo.");
        String normalizado = nomeAlergeno.trim().toLowerCase(Locale.ROOT);
        for (Alergeno a : Alergeno.values()) {
            if (a.getNome().equals(normalizado) || a.name().toLowerCase(Locale.ROOT).equals(normalizado)) {
                return ehAlergicoA(a);
            }
        }
        return false;
    }

    public List<String> listarAlergias() {
        List<String> resultado = new ArrayList<>();
        for (Alergeno a : Alergeno.values()) {
            if (ehAlergicoA(a)) {
                resultado.add(a.getNome());
            }
        }
        return Collections.unmodifiableList(resultado);
    }
}
