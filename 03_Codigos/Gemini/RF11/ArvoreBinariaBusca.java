import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ArvoreBinariaBusca {
    private static class No {
        int valor;
        No esquerda;
        No direita;

        No(int valor) {
            this.valor = valor;
        }
    }

    private No raiz;

    public void inserir(int valor) {
        if (raiz == null) {
            raiz = new No(valor);
            return;
        }
        No atual = raiz;
        while (true) {
            if (valor <= atual.valor) {
                if (atual.esquerda == null) {
                    atual.esquerda = new No(valor);
                    return;
                }
                atual = atual.esquerda;
            } else {
                if (atual.direita == null) {
                    atual.direita = new No(valor);
                    return;
                }
                atual = atual.direita;
            }
        }
    }

    public void inserirTodos(Iterable<Integer> valores) {
        Objects.requireNonNull(valores, "A colecao de valores nao pode ser nula.");
        for (Integer valor : valores) {
            Objects.requireNonNull(valor, "Valor nulo nao permitido.");
            inserir(valor);
        }
    }

    public boolean pesquisar(int valor) {
        No atual = raiz;
        while (atual != null) {
            if (valor == atual.valor) {
                return true;
            }
            atual = (valor < atual.valor) ? atual.esquerda : atual.direita;
        }
        return false;
    }

    public List<Integer> listarEmOrdem() {
        List<Integer> resultado = new ArrayList<>();
        percorrerEmOrdem(raiz, resultado);
        return Collections.unmodifiableList(resultado);
    }

    private void percorrerEmOrdem(No no, List<Integer> lista) {
        if (no == null) {
            return;
        }
        percorrerEmOrdem(no.esquerda, lista);
        lista.add(no.valor);
        percorrerEmOrdem(no.direita, lista);
    }
}
