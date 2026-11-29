import java.util.ArrayDeque;
import java.util.Deque;

public class MatchingBrackets {
    public boolean isBalanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char character : text.toCharArray()) {
            switch (character) {
                case '(' -> stack.push(')');
                case '[' -> stack.push(']');
                case '{' -> stack.push('}');

                case ')', ']', '}' -> {
                    if (stack.isEmpty()
                            || stack.pop() != character) {
                        return false;
                    }
                }

                default -> {
                }
            }
        }

        return stack.isEmpty();
    }
}
