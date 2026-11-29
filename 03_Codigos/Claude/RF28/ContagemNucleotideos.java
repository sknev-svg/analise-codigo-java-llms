import java.util.LinkedHashMap;
import java.util.Map;

public final class ContagemNucleotideos {
    private ContagemNucleotideos() {
    }

    public static Map<Character, Integer> contar(String dna) {
        if (dna == null) {
            throw new IllegalArgumentException("Sequência nula.");
        }
        int a = 0;
        int c = 0;
        int g = 0;
        int t = 0;
        for (int i = 0; i < dna.length(); i++) {
            switch (dna.charAt(i)) {
                case 'A':
                    a++;
                    break;
                case 'C':
                    c++;
                    break;
                case 'G':
                    g++;
                    break;
                case 'T':
                    t++;
                    break;
                default:
                    throw new IllegalArgumentException("Nucleotídeo inválido: " + dna.charAt(i));
            }
        }
        Map<Character, Integer> resultado = new LinkedHashMap<>();
        resultado.put('A', a);
        resultado.put('C', c);
        resultado.put('G', g);
        resultado.put('T', t);
        return resultado;
    }
}
