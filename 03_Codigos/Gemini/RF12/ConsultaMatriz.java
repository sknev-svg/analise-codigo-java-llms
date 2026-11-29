import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ConsultaMatriz {
    private final List<List<Integer>> matriz;
    private final int totalLinhas;
    private final int totalColunas;

    public ConsultaMatriz(String textoMatriz) {
        Objects.requireNonNull(textoMatriz, "O texto da matriz nao pode ser nulo.");
        if (textoMatriz.isBlank()) {
            throw new IllegalArgumentException("A matriz nao pode estar vazia.");
        }

        String[] linhasBrutas = textoMatriz.split("\\R");
        List<List<Integer>> linhasProcessadas = new ArrayList<>();
        int colunasEsperadas = -1;

        for (String linhaBruta : linhasBrutas) {
            String limpa = linhaBruta.trim();
            if (limpa.isEmpty()) {
                continue;
            }
            String[] tokens = limpa.split("\\s+");
            if (colunasEsperadas == -1) {
                colunasEsperadas = tokens.length;
            } else if (tokens.length != colunasEsperadas) {
                throw new IllegalArgumentException("Todas as linhas da matriz devem ter a mesma quantidade de colunas.");
            }

            List<Integer> linha = new ArrayList<>(tokens.length);
            for (String token : tokens) {
                linha.add(Integer.parseInt(token));
            }
            linhasProcessadas.add(Collections.unmodifiableList(linha));
        }

        if (linhasProcessadas.isEmpty()) {
            throw new IllegalArgumentException("A matriz nao contem elementos validos.");
        }

        this.matriz = Collections.unmodifiableList(linhasProcessadas);
        this.totalLinhas = this.matriz.size();
        this.totalColunas = colunasEsperadas;
    }

    public List<Integer> obterLinha(int indiceLinha) {
        if (indiceLinha < 1 || indiceLinha > totalLinhas) {
            throw new IndexOutOfBoundsException("Indice de linha invalido: " + indiceLinha);
        }
        return matriz.get(indiceLinha - 1);
    }

    public List<Integer> obterColuna(int indiceColuna) {
        if (indiceColuna < 1 || indiceColuna > totalColunas) {
            throw new IndexOutOfBoundsException("Indice de coluna invalido: " + indiceColuna);
        }
        List<Integer> coluna = new ArrayList<>(totalLinhas);
        int colZeroBased = indiceColuna - 1;
        for (List<Integer> linha : matriz) {
            coluna.add(linha.get(colZeroBased));
        }
        return Collections.unmodifiableList(coluna);
    }

    public int getTotalLinhas() {
        return totalLinhas;
    }

    public int getTotalColunas() {
        return totalColunas;
    }
}
