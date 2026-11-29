public class Pangram {
    public boolean isPangram(String sentence) {
        int mask = 0;

        for (char character : sentence.toCharArray()) {
            if (character >= 'A' && character <= 'Z') {
                character = (char) (character + 'a' - 'A');
            }

            if (character >= 'a' && character <= 'z') {
                mask |= 1 << (character - 'a');
            }
        }

        return mask == (1 << 26) - 1;
    }
}
