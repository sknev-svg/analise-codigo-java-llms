public class PhoneNumber {
    public String normalize(String phone) {
        String input = phone.strip();

        if (input.startsWith("+")) {
            if (!input.startsWith("+1")) {
                throw new IllegalArgumentException(
                        "Invalid country code");
            }

            input = input.substring(1);
        }

        if (!input.matches("[0-9\\s.()\\-]+")) {
            throw new IllegalArgumentException(
                    "Invalid characters");
        }

        String digits = input.replaceAll("[^0-9]", "");

        if (phone.strip().startsWith("+")
                && digits.length() != 11) {
            throw new IllegalArgumentException(
                    "Invalid international number");
        }

        if (digits.length() == 11
                && digits.charAt(0) == '1') {
            digits = digits.substring(1);
        }

        if (!digits.matches("[2-9][0-9]{2}[2-9][0-9]{6}")) {
            throw new IllegalArgumentException(
                    "Invalid phone number");
        }

        return digits;
    }
}
