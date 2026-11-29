import java.util.*;

public class IntegerSet {
    private final Set<Integer> elements = new HashSet<>();

    public IntegerSet(int... values) {
        for (int value : values) {
            elements.add(value);
        }
    }

    public void add(int value) {
        elements.add(value);
    }

    public boolean contains(int value) {
        return elements.contains(value);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public boolean isSubsetOf(IntegerSet other) {
        return other.elements.containsAll(elements);
    }

    public boolean isDisjoint(IntegerSet other) {
        return Collections.disjoint(elements, other.elements);
    }

    public IntegerSet union(IntegerSet other) {
        IntegerSet result = new IntegerSet();
        result.elements.addAll(elements);
        result.elements.addAll(other.elements);
        return result;
    }

    public IntegerSet intersection(IntegerSet other) {
        IntegerSet result = new IntegerSet();
        result.elements.addAll(elements);
        result.elements.retainAll(other.elements);
        return result;
    }

    public IntegerSet difference(IntegerSet other) {
        IntegerSet result = new IntegerSet();
        result.elements.addAll(elements);
        result.elements.removeAll(other.elements);
        return result;
    }

    public Set<Integer> getElements() {
        return Set.copyOf(elements);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof IntegerSet other
                && elements.equals(other.elements);
    }

    @Override
    public int hashCode() {
        return elements.hashCode();
    }
}
