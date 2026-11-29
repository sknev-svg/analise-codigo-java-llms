public class RnaTranscription {
    public String transcribe(String dna) {
        StringBuilder rna = new StringBuilder(dna.length());

        for (char nucleotide : dna.toCharArray()) {
            char complement = switch (nucleotide) {
                case 'G' -> 'C';
                case 'C' -> 'G';
                case 'T' -> 'A';
                case 'A' -> 'U';
                default -> throw new IllegalArgumentException(
                        "Invalid nucleotide");
            };

            rna.append(complement);
        }

        return rna.toString();
    }
}
