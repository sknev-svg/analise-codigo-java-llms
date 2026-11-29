public class Isogram {
    public boolean isIsogram(String text) {
        int mask = 0;

        for (char character : text.toCharArray()) {
            if (character == ' ' || character == '-') {
                continue;
            }

            if (character >= 'A' && character <= 'Z') {
                character = (char) (character + 'a' - 'A');
            }

            if (character < 'a' || character > 'z') {
                throw new IllegalArgumentException(
                        "Invalid character");
            }

            int bit = 1 << (character - 'a');

            if ((mask & bit) != 0) {
                return false;
            }

            mask |= bit;
        }

        return true;
    }
}
