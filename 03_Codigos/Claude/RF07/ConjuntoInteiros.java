import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ConjuntoInteiros {
    private final Set<Integer> elementos = new HashSet<>();

    public ConjuntoInteiros(int... valores) {
        for (int v : valores) {
            elementos.add(v);
        }
    }

    public ConjuntoInteiros(Collection<Integer> valores) {
        elementos.addAll(valores);
    }

    public boolean inserir(int valor) {
        return elementos.add(valor);
    }

    public boolean contem(int valor) {
        return elementos.contains(valor);
    }

    public boolean estaVazio() {
        return elementos.isEmpty();
    }

    public int tamanho() {
        return elementos.size();
    }

    public boolean subconjuntoDe(ConjuntoInteiros outro) {
        return outro.elementos.containsAll(elementos);
    }

    public boolean disjuntoDe(ConjuntoInteiros outro) {
        for (Integer e : elementos) {
            if (outro.elementos.contains(e)) {
                return false;
            }
        }
        return true;
    }

    public ConjuntoInteiros uniao(ConjuntoInteiros outro) {
        Set<Integer> r = new HashSet<>(elementos);
        r.addAll(outro.elementos);
        return new ConjuntoInteiros(r);
    }

    public ConjuntoInteiros interseccao(ConjuntoInteiros outro) {
        Set<Integer> r = new HashSet<>(elementos);
        r.retainAll(outro.elementos);
        return new ConjuntoInteiros(r);
    }

    public ConjuntoInteiros diferenca(ConjuntoInteiros outro) {
        Set<Integer> r = new HashSet<>(elementos);
        r.removeAll(outro.elementos);
        return new ConjuntoInteiros(r);
    }

    public List<Integer> valores() {
        List<Integer> lista = new ArrayList<>(elementos);
        Collections.sort(lista);
        return lista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ConjuntoInteiros)) return false;
        return elementos.equals(((ConjuntoInteiros) o).elementos);
    }

    @Override
    public int hashCode() {
        return elementos.hashCode();
    }

    @Override
    public String toString() {
        return valores().toString();
    }
}
