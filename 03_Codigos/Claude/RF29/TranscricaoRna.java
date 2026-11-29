public final class TranscricaoRna {
    private TranscricaoRna() {
    }

    public static String transcrever(String dna) {
        if (dna == null) {
            throw new IllegalArgumentException("Sequência nula.");
        }
        StringBuilder sb = new StringBuilder(dna.length());
        for (int i = 0; i < dna.length(); i++) {
            switch (dna.charAt(i)) {
                case 'G':
                    sb.append('C');
                    break;
                case 'C':
                    sb.append('G');
                    break;
                case 'T':
                    sb.append('A');
                    break;
                case 'A':
                    sb.append('U');
                    break;
                default:
                    throw new IllegalArgumentException("Nucleotídeo inválido: " + dna.charAt(i));
            }
        }
        return sb.toString();
    }
}
