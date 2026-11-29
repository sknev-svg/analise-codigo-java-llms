import java.util.Arrays;
import java.util.NoSuchElementException;

public class BufferCircular<T> {
    private final Object[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;

    public BufferCircular(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser um inteiro positivo.");
        }
        this.elementos = new Object[capacidade];
        this.inicio = 0;
        this.fim = 0;
        this.tamanho = 0;
    }

    public void escrever(T item) {
        if (estaCheio()) {
            throw new IllegalStateException("O buffer circular esta cheio.");
        }
        elementos[fim] = item;
        fim = (fim + 1) % elementos.length;
        tamanho++;
    }

    public void sobrescrever(T item) {
        if (estaCheio()) {
            elementos[inicio] = item;
            inicio = (inicio + 1) % elementos.length;
            fim = inicio;
        } else {
            escrever(item);
        }
    }

    @SuppressWarnings("unchecked")
    public T ler() {
        if (estaVazio()) {
            throw new NoSuchElementException("O buffer circular esta vazio.");
        }
        T item = (T) elementos[inicio];
        elementos[inicio] = null;
        inicio = (inicio + 1) % elementos.length;
        tamanho--;
        return item;
    }

    public void limpar() {
        Arrays.fill(elementos, null);
        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public boolean estaVazio() {
        return tamanho == 0;
    }

    public boolean estaCheio() {
        return tamanho == elementos.length;
    }

    public int getTamanho() {
        return tamanho;
    }

    public int getCapacidade() {
        return elementos.length;
    }
}
