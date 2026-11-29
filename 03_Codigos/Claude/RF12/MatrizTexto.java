import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MatrizTexto {
    private final int[][] valores;

    public MatrizTexto(String texto) {
        Objects.requireNonNull(texto, "texto");
        if (texto.isBlank()) {
            throw new IllegalArgumentException("Matriz vazia.");
        }
        String[] linhas = texto.strip().split("\\R+");
        int[][] m = new int[linhas.length][];
        int largura = -1;
        for (int i = 0; i < linhas.length; i++) {
            String linha = linhas[i].strip();
            if (linha.isEmpty()) {
                throw new IllegalArgumentException("Linha vazia na matriz.");
            }
            String[] partes = linha.split("\\s+");
            if (largura == -1) {
                largura = partes.length;
            } else if (partes.length != largura) {
                throw new IllegalArgumentException("A matriz não é retangular.");
            }
            m[i] = new int[partes.length];
            for (int j = 0; j < partes.length; j++) {
                m[i][j] = Integer.parseInt(partes[j]);
            }
        }
        this.valores = m;
    }

    public List<Integer> linha(int indice) {
        int i = Objects.checkIndex(indice - 1, valores.length);
        List<Integer> resultado = new ArrayList<>();
        for (int v : valores[i]) {
            resultado.add(v);
        }
        return resultado;
    }

    public List<Integer> coluna(int indice) {
        int j = Objects.checkIndex(indice - 1, valores[0].length);
        List<Integer> resultado = new ArrayList<>();
        for (int[] linha : valores) {
            resultado.add(linha[j]);
        }
        return resultado;
    }
}
