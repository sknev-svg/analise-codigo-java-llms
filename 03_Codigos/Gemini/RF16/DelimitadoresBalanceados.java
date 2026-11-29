import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class DelimitadoresBalanceados {
    public boolean estaBalanceado(String texto) {
        Objects.requireNonNull(texto, "O texto nao pode ser nulo.");

        Deque<Character> pilha = new ArrayDeque<>();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case '(', '[', '{' -> pilha.push(c);
                case ')' -> {
                    if (pilha.isEmpty() || pilha.pop() != '(') {
                        return false;
                    }
                }
                case ']' -> {
                    if (pilha.isEmpty() || pilha.pop() != '[') {
                        return false;
                    }
                }
                case '}' -> {
                    if (pilha.isEmpty() || pilha.pop() != '{') {
                        return false;
                    }
                }
                default -> {
                }
            }
        }
        return pilha.isEmpty();
    }
}
