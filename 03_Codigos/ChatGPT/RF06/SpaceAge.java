import java.util.Locale;

public class SpaceAge {
    private static final double EARTH_YEAR = 31557600.0;

    private final long seconds;

    public SpaceAge(long seconds) {
        this.seconds = seconds;
    }

    public double ageOn(String planet) {
        double period = switch (
                planet.toLowerCase(Locale.ROOT)) {
            case "mercury", "mercúrio" -> 0.2408467;
            case "venus", "vênus" -> 0.61519726;
            case "earth", "terra" -> 1.0;
            case "mars", "marte" -> 1.8808158;
            case "jupiter", "júpiter" -> 11.862615;
            case "saturn", "saturno" -> 29.447498;
            case "uranus", "urano" -> 84.016846;
            case "neptune", "netuno" -> 164.79132;
            default -> throw new IllegalArgumentException(
                    "Unknown planet");
        };

        return seconds / (EARTH_YEAR * period);
    }
}
