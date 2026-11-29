import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsultaAlergias {
    public enum Alergeno {
        OVOS(1),
        AMENDOIM(2),
        FRUTOS_DO_MAR(4),
        MORANGO(8),
        TOMATE(16),
        CHOCOLATE(32),
        POLEN(64),
        GATOS(128);

        private final int valor;

        Alergeno(int valor) {
            this.valor = valor;
        }

        public int getValor() {
            return valor;
        }
    }

    private final int pontuacao;

    public ConsultaAlergias(int pontuacao) {
        if (pontuacao < 0) {
            throw new IllegalArgumentException("A pontuação não pode ser negativa.");
        }
        this.pontuacao = pontuacao;
    }

    public boolean temAlergia(Alergeno alergeno) {
        if (alergeno == null) {
            throw new IllegalArgumentException("Item desconhecido.");
        }
        return (pontuacao & alergeno.getValor()) != 0;
    }

    public boolean temAlergia(String item) {
        if (item == null) {
            throw new IllegalArgumentException("Item desconhecido.");
        }
        String normalizado = Normalizer.normalize(item.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", "_")
                .toUpperCase(Locale.ROOT);
        try {
            return temAlergia(Alergeno.valueOf(normalizado));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Item desconhecido: " + item);
        }
    }

    public List<Alergeno> itens() {
        List<Alergeno> resultado = new ArrayList<>();
        for (Alergeno a : Alergeno.values()) {
            if ((pontuacao & a.getValor()) != 0) {
                resultado.add(a);
            }
        }
        return resultado;
    }
}
