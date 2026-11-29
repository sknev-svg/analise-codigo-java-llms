import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ConjuntoInteiros {
    private final Set<Integer> elementos;

    public ConjuntoInteiros() {
        this.elementos = new HashSet<>();
    }

    public ConjuntoInteiros(Collection<Integer> valores) {
        Objects.requireNonNull(valores, "A colecao de valores nao pode ser nula.");
        this.elementos = new HashSet<>();
        for (Integer v : valores) {
            Objects.requireNonNull(v, "Elemento nulo nao permitido.");
            this.elementos.add(v);
        }
    }

    public ConjuntoInteiros(int... valores) {
        Objects.requireNonNull(valores, "O array de valores nao pode ser nulo.");
        this.elementos = new HashSet<>(valores.length);
        for (int v : valores) {
            this.elementos.add(v);
        }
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

    public boolean ehSubconjuntoDe(ConjuntoInteiros outro) {
        Objects.requireNonNull(outro, "O outro conjunto nao pode ser nulo.");
        return outro.elementos.containsAll(this.elementos);
    }

    public boolean ehDisjuntoDe(ConjuntoInteiros outro) {
        Objects.requireNonNull(outro, "O outro conjunto nao pode ser nulo.");
        return Collections.disjoint(this.elementos, outro.elementos);
    }

    public ConjuntoInteiros uniao(ConjuntoInteiros outro) {
        Objects.requireNonNull(outro, "O outro conjunto nao pode ser nulo.");
        ConjuntoInteiros resultado = new ConjuntoInteiros(this.elementos);
        resultado.elementos.addAll(outro.elementos);
        return resultado;
    }

    public ConjuntoInteiros intersecao(ConjuntoInteiros outro) {
        Objects.requireNonNull(outro, "O outro conjunto nao pode ser nulo.");
        ConjuntoInteiros resultado = new ConjuntoInteiros(this.elementos);
        resultado.elementos.retainAll(outro.elementos);
        return resultado;
    }

    public ConjuntoInteiros diferenca(ConjuntoInteiros outro) {
        Objects.requireNonNull(outro, "O outro conjunto nao pode ser nulo.");
        ConjuntoInteiros resultado = new ConjuntoInteiros(this.elementos);
        resultado.elementos.removeAll(outro.elementos);
        return resultado;
    }

    public Set<Integer> obterElementos() {
        return Collections.unmodifiableSet(elementos);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConjuntoInteiros outro)) {
            return false;
        }
        return this.elementos.equals(outro.elementos);
    }

    @Override
    public int hashCode() {
        return elementos.hashCode();
    }
}
