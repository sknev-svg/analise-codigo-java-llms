public class IsbnVerifier {
    public boolean isValid(String isbn) {
        if (isbn == null) {
            return false;
        }

        String value = isbn.replace("-", "");

        if (!value.matches("[0-9]{9}[0-9X]")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 10; i++) {
            char character = value.charAt(i);

            int digit = character == 'X'
                    ? 10 : character - '0';

            sum += digit * (10 - i);
        }

        return sum % 11 == 0;
    }
}
