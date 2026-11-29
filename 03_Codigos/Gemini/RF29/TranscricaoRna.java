import java.util.Objects;

public class TranscricaoRna {
    public String transcrever(String dna) {
        Objects.requireNonNull(dna, "A cadeia de DNA nao pode ser nula.");

        StringBuilder rna = new StringBuilder(dna.length());
        for (int i = 0; i < dna.length(); i++) {
            char nucleotideo = dna.charAt(i);
            switch (nucleotideo) {
                case 'G' -> rna.append('C');
                case 'C' -> rna.append('G');
                case 'T' -> rna.append('A');
                case 'A' -> rna.append('U');
                default -> throw new IllegalArgumentException("Nucleotideo de DNA invalido: " + nucleotideo);
            }
        }
        return rna.toString();
    }
}
