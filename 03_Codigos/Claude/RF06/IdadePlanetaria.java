import java.text.Normalizer;
import java.util.Locale;

public final class IdadePlanetaria {
    private static final double SEGUNDOS_POR_ANO_TERRESTRE = 31_557_600.0;

    public enum Planeta {
        MERCURIO(0.2408467),
        VENUS(0.61519726),
        TERRA(1.0),
        MARTE(1.8808158),
        JUPITER(11.862615),
        SATURNO(29.447498),
        URANO(84.016846),
        NETUNO(164.79132);

        private final double periodoEmAnosTerrestres;

        Planeta(double periodoEmAnosTerrestres) {
            this.periodoEmAnosTerrestres = periodoEmAnosTerrestres;
        }

        public double getPeriodoEmAnosTerrestres() {
            return periodoEmAnosTerrestres;
        }
    }

    private IdadePlanetaria() {
    }

    public static double idadeEmAnos(long segundos, Planeta planeta) {
        if (planeta == null) {
            throw new IllegalArgumentException("Planeta desconhecido.");
        }
        if (segundos < 0) {
            throw new IllegalArgumentException("A idade em segundos não pode ser negativa.");
        }
        return segundos / (SEGUNDOS_POR_ANO_TERRESTRE * planeta.getPeriodoEmAnosTerrestres());
    }

    public static double idadeEmAnos(long segundos, String nomePlaneta) {
        if (nomePlaneta == null) {
            throw new IllegalArgumentException("Planeta desconhecido.");
        }
        String normalizado = Normalizer.normalize(nomePlaneta.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toUpperCase(Locale.ROOT);
        try {
            return idadeEmAnos(segundos, Planeta.valueOf(normalizado));
        } catch (IllegalArgumentException e) {
            if (segundos < 0) {
                throw e;
            }
            throw new IllegalArgumentException("Planeta desconhecido: " + nomePlaneta);
        }
    }
}
