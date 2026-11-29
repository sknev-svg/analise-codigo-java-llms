import java.util.Arrays;

public final class BufferCircular<T> {
    private final Object[] itens;
    private int inicio;
    private int tamanho;

    public BufferCircular(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser positiva.");
        }
        this.itens = new Object[capacidade];
    }

    public void escrever(T item) {
        if (tamanho == itens.length) {
            throw new IllegalStateException("Buffer cheio.");
        }
        itens[(inicio + tamanho) % itens.length] = item;
        tamanho++;
    }

    @SuppressWarnings("unchecked")
    public T ler() {
        if (tamanho == 0) {
            throw new IllegalStateException("Buffer vazio.");
        }
        T item = (T) itens[inicio];
        itens[inicio] = null;
        inicio = (inicio + 1) % itens.length;
        tamanho--;
        return item;
    }

    public void sobrescrever(T item) {
        if (tamanho == itens.length) {
            itens[inicio] = item;
            inicio = (inicio + 1) % itens.length;
        } else {
            escrever(item);
        }
    }

    public void limpar() {
        Arrays.fill(itens, null);
        inicio = 0;
        tamanho = 0;
    }

    public int tamanho() {
        return tamanho;
    }

    public int capacidade() {
        return itens.length;
    }

    public boolean estaVazio() {
        return tamanho == 0;
    }

    public boolean estaCheio() {
        return tamanho == itens.length;
    }
}
