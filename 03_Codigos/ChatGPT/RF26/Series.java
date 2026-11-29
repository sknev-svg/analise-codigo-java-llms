import java.util.ArrayList;
import java.util.List;

public class Series {
    private final String digits;

    public Series(String digits) {
        this.digits = digits;
    }

    public List<String> slices(int length) {
        if (digits.isEmpty()
                || length <= 0
                || length > digits.length()) {
            throw new IllegalArgumentException(
                    "Invalid slice length");
        }

        List<String> result = new ArrayList<>();

        for (int i = 0; i <= digits.length() - length; i++) {
            result.add(digits.substring(i, i + length));
        }

        return result;
    }
}
