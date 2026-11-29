import java.util.*;

public class HighScores {
    private final List<Integer> scores;

    public HighScores(List<Integer> scores) {
        if (scores.isEmpty()) {
            throw new IllegalArgumentException("Empty scores");
        }

        this.scores = List.copyOf(scores);
    }

    public List<Integer> getScores() {
        return scores;
    }

    public int latest() {
        return scores.get(scores.size() - 1);
    }

    public int personalBest() {
        return Collections.max(scores);
    }

    public List<Integer> personalTopThree() {
        return scores.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
    }
}
