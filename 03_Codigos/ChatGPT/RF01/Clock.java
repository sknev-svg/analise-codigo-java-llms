public class Clock {
    private int minutes;

    public Clock(int hours, int minutes) {
        this.minutes = (int) Math.floorMod(
                hours * 60L + minutes, 1440L);
    }

    public void addMinutes(int amount) {
        minutes = (int) Math.floorMod(
                (long) minutes + amount, 1440L);
    }

    public void subtractMinutes(int amount) {
        minutes = (int) Math.floorMod(
                (long) minutes - amount, 1440L);
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.ROOT,
                "%02d:%02d", minutes / 60, minutes % 60);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Clock other
                && minutes == other.minutes;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(minutes);
    }
}
