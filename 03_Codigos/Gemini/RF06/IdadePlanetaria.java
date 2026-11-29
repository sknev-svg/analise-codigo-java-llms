import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.Normalizer;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class IdadePlanetaria {
    private static final double SEGUNDOS_ANO_TERRESTRE = 31_557_600.0;

    private static final Map<String, Double> PERIODOS_ORBITAIS = Map.of(
        "mercurio", 0.2408467,
        "venus", 0.61519726,
        "terra", 1.0,
        "marte", 1.8808158,
        "jupiter", 11.862615,
        "saturno", 29.447498,
        "urano", 84.016846,
        "netuno", 164.79132
    );

    public double calcularIdade(double idadeEmSegundos, String planeta) {
        Objects.requireNonNull(planeta, "O nome do planeta nao pode ser nulo.");
        if (Double.isNaN(idadeEmSegundos) || Double.isInfinite(idadeEmSegundos) || idadeEmSegundos < 0) {
            throw new IllegalArgumentException("A idade em segundos deve ser um numero valido e nao negativo.");
        }

        String chave = normalizarNome(planeta);
        Double periodoOrbital = PERIODOS_ORBITAIS.get(chave);
        if (periodoOrbital == null) {
            throw new IllegalArgumentException("Planeta desconhecido: " + planeta);
        }

        double anosTerrestres = idadeEmSegundos / SEGUNDOS_ANO_TERRESTRE;
        double idadePlaneta = anosTerrestres / periodoOrbital;

        return BigDecimal.valueOf(idadePlaneta)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private String normalizarNome(String nome) {
        String semAcentos = Normalizer.normalize(nome.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return semAcentos.toLowerCase(Locale.ROOT);
    }
}
