import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SequenciaGestos {
    public List<String> converter(int codigo) {
        if (codigo < 0 || codigo > 31) {
            throw new IllegalArgumentException("O codigo deve estar entre 0 e 31.");
        }

        List<String> gestos = new ArrayList<>();
        if ((codigo & 1) != 0) {
            gestos.add("wink");
        }
        if ((codigo & 2) != 0) {
            gestos.add("double blink");
        }
        if ((codigo & 4) != 0) {
            gestos.add("close your eyes");
        }
        if ((codigo & 8) != 0) {
            gestos.add("jump");
        }
        if ((codigo & 16) != 0) {
            Collections.reverse(gestos);
        }

        return Collections.unmodifiableList(gestos);
    }
}
