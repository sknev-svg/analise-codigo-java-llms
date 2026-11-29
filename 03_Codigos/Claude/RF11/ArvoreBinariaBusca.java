import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class ArvoreBinariaBusca {
    private static final class No {
        final int valor;
        No esquerda;
        No direita;

        No(int valor) {
            this.valor = valor;
        }
    }

    private No raiz;

    public void inserir(int valor) {
        No novo = new No(valor);
        if (raiz == null) {
            raiz = novo;
            return;
        }
        No atual = raiz;
        while (true) {
            if (valor <= atual.valor) {
                if (atual.esquerda == null) {
                    atual.esquerda = novo;
                    return;
                }
                atual = atual.esquerda;
            } else {
                if (atual.direita == null) {
                    atual.direita = novo;
                    return;
                }
                atual = atual.direita;
            }
        }
    }

    public void inserirTodos(int... valores) {
        for (int v : valores) {
            inserir(v);
        }
    }

    public boolean contem(int valor) {
        No atual = raiz;
        while (atual != null) {
            if (valor == atual.valor) {
                return true;
            }
            atual = valor < atual.valor ? atual.esquerda : atual.direita;
        }
        return false;
    }

    public List<Integer> emOrdem() {
        List<Integer> resultado = new ArrayList<>();
        Deque<No> pilha = new ArrayDeque<>();
        No atual = raiz;
        while (atual != null || !pilha.isEmpty()) {
            while (atual != null) {
                pilha.push(atual);
                atual = atual.esquerda;
            }
            atual = pilha.pop();
            resultado.add(atual.valor);
            atual = atual.direita;
        }
        return resultado;
    }
}
