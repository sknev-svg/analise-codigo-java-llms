import java.util.*;

public class School {
    private final Map<Integer, TreeSet<String>> grades =
            new TreeMap<>();

    private final Set<String> students = new HashSet<>();

    public boolean enroll(String name, int grade) {
        Objects.requireNonNull(name);

        if (!students.add(name)) {
            return false;
        }

        grades.computeIfAbsent(grade, key -> new TreeSet<>())
                .add(name);

        return true;
    }

    public List<String> getGrade(int grade) {
        return new ArrayList<>(
                grades.getOrDefault(grade, new TreeSet<>()));
    }

    public List<String> getStudents() {
        List<String> result = new ArrayList<>();

        for (Set<String> names : grades.values()) {
            result.addAll(names);
        }

        return result;
    }
}
