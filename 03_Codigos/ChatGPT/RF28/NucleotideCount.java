import java.util.LinkedHashMap;
import java.util.Map;

public class NucleotideCount {
    public Map<Character, Integer> count(String dna) {
        Map<Character, Integer> counts =
                new LinkedHashMap<>();

        counts.put('A', 0);
        counts.put('C', 0);
        counts.put('G', 0);
        counts.put('T', 0);

        for (char nucleotide : dna.toCharArray()) {
            if (!counts.containsKey(nucleotide)) {
                throw new IllegalArgumentException(
                        "Invalid nucleotide");
            }

            counts.put(nucleotide,
                    counts.get(nucleotide) + 1);
        }

        return counts;
    }
}
