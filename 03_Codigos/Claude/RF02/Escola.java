import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class Escola {
    public record Aluno(String nome, int serie) {
    }

    private final Set<String> nomesMatriculados = new HashSet<>();
    private final List<Aluno> alunos = new ArrayList<>();

    public boolean matricular(String nome, int serie) {
        Objects.requireNonNull(nome, "nome");
        if (!nomesMatriculados.add(nome)) {
            return false;
        }
        alunos.add(new Aluno(nome, serie));
        return true;
    }

    public List<String> nomesDaSerie(int serie) {
        List<String> resultado = new ArrayList<>();
        for (Aluno a : alunos) {
            if (a.serie() == serie) {
                resultado.add(a.nome());
            }
        }
        resultado.sort(Comparator.naturalOrder());
        return resultado;
    }

    public List<Aluno> listaGeral() {
        List<Aluno> copia = new ArrayList<>(alunos);
        copia.sort(Comparator.comparingInt(Aluno::serie).thenComparing(Aluno::nome));
        return copia;
    }
}
