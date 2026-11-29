import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

public class MatriculaPorSerie {
    public record RegistroAluno(String nome, int serie) {
    }

    private final Set<String> alunosMatriculados = new HashSet<>();
    private final Map<Integer, List<String>> alunosPorSerie = new TreeMap<>();

    public boolean matricular(String nome, int serie) {
        Objects.requireNonNull(nome, "Nome do aluno nao pode ser nulo.");
        if (!alunosMatriculados.add(nome)) {
            return false;
        }
        alunosPorSerie.computeIfAbsent(serie, k -> new ArrayList<>()).add(nome);
        return true;
    }

    public List<String> listarPorSerie(int serie) {
        List<String> lista = alunosPorSerie.get(serie);
        if (lista == null || lista.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> copiaOrdenada = new ArrayList<>(lista);
        Collections.sort(copiaOrdenada);
        return Collections.unmodifiableList(copiaOrdenada);
    }

    public List<RegistroAluno> listarGeral() {
        if (alunosPorSerie.isEmpty()) {
            return Collections.emptyList();
        }
        List<RegistroAluno> resultado = new ArrayList<>(alunosMatriculados.size());
        for (Map.Entry<Integer, List<String>> entrada : alunosPorSerie.entrySet()) {
            int serie = entrada.getKey();
            List<String> nomesOrdenados = new ArrayList<>(entrada.getValue());
            nomesOrdenados.sort(Comparator.naturalOrder());
            for (String nome : nomesOrdenados) {
                resultado.add(new RegistroAluno(nome, serie));
            }
        }
        return Collections.unmodifiableList(resultado);
    }
}
