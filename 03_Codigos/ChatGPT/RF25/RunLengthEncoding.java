public class RunLengthEncoding {
    public String encode(String text) {
        if (text.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= text.length(); i++) {
            if (i < text.length()
                    && text.charAt(i) == text.charAt(i - 1)) {
                count++;
            } else {
                if (count > 1) {
                    result.append(count);
                }

                result.append(text.charAt(i - 1));
                count = 1;
            }
        }

        return result.toString();
    }

    public String decode(String text) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        boolean hasCount = false;

        for (char character : text.toCharArray()) {
            if (character >= '0' && character <= '9') {
                count = Math.addExact(
                        Math.multiplyExact(count, 10),
                        character - '0');

                hasCount = true;
            } else {
                int repetitions = hasCount ? count : 1;

                if (repetitions <= 0) {
                    throw new IllegalArgumentException(
                            "Invalid repetition count");
                }

                result.append(
                        String.valueOf(character)
                                .repeat(repetitions));

                count = 0;
                hasCount = false;
            }
        }

        if (hasCount) {
            throw new IllegalArgumentException(
                    "Missing character after count");
        }

        return result.toString();
    }
}
