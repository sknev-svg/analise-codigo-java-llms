import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public final class DelimitadoresBalanceados {
    private DelimitadoresBalanceados() {
    }

    public static boolean estaBalanceado(String texto) {
        Objects.requireNonNull(texto, "texto");
        Deque<Character> pilha = new ArrayDeque<>();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case '(':
                    pilha.push(')');
                    break;
                case '[':
                    pilha.push(']');
                    break;
                case '{':
                    pilha.push('}');
                    break;
                case ')':
                case ']':
                case '}':
                    if (pilha.isEmpty() || pilha.pop() != c) {
                        return false;
                    }
                    break;
                default:
                    break;
            }
        }
        return pilha.isEmpty();
    }
}
