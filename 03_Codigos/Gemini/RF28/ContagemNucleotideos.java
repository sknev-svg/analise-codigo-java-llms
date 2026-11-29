import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class ContagemNucleotideos {
    public Map<Character, Integer> contar(String dna) {
        Objects.requireNonNull(dna, "A sequencia de DNA nao pode ser nula.");

        int a = 0;
        int c = 0;
        int g = 0;
        int t = 0;

        for (int i = 0; i < dna.length(); i++) {
            switch (dna.charAt(i)) {
                case 'A' -> a++;
                case 'C' -> c++;
                case 'G' -> g++;
                case 'T' -> t++;
                default -> throw new IllegalArgumentException("Nucleotideo invalido na sequencia: " + dna.charAt(i));
            }
        }

        Map<Character, Integer> contagens = new LinkedHashMap<>(4);
        contagens.put('A', a);
        contagens.put('C', c);
        contagens.put('G', g);
        contagens.put('T', t);
        return Map.copyOf(contagens);
    }
}
