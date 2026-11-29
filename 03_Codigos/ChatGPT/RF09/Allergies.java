import java.util.*;

public class Allergies {
    public enum Allergen {
        EGGS(1),
        PEANUTS(2),
        SHELLFISH(4),
        STRAWBERRIES(8),
        TOMATOES(16),
        CHOCOLATE(32),
        POLLEN(64),
        CATS(128);

        private final int value;

        Allergen(int value) {
            this.value = value;
        }
    }

    private final int score;

    public Allergies(int score) {
        if (score < 0) {
            throw new IllegalArgumentException("Invalid score");
        }

        this.score = score;
    }

    public boolean isAllergicTo(Allergen allergen) {
        return (score & allergen.value) != 0;
    }

    public List<Allergen> getAllergies() {
        List<Allergen> result = new ArrayList<>();

        for (Allergen allergen : Allergen.values()) {
            if (isAllergicTo(allergen)) {
                result.add(allergen);
            }
        }

        return result;
    }
}
