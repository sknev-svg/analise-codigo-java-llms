import java.util.Objects;

public class SimuladorRobo {
    public enum Direcao {
        NORTE(0, 1),
        LESTE(1, 0),
        SUL(0, -1),
        OESTE(-1, 0);

        private final int dx;
        private final int dy;

        Direcao(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public Direcao girarEsquerda() {
            Direcao[] valores = values();
            return valores[(this.ordinal() + 3) % 4];
        }

        public Direcao girarDireita() {
            Direcao[] valores = values();
            return valores[(this.ordinal() + 1) % 4];
        }
    }

    private int x;
    private int y;
    private Direcao direcao;

    public SimuladorRobo(int xInicial, int yInicial, Direcao direcaoInicial) {
        this.direcao = Objects.requireNonNull(direcaoInicial, "Direcao inicial nao pode ser nula.");
        this.x = xInicial;
        this.y = yInicial;
    }

    public void executar(String comandos) {
        Objects.requireNonNull(comandos, "Sequencia de comandos nao pode ser nula.");
        for (int i = 0; i < comandos.length(); i++) {
            char cmd = comandos.charAt(i);
            if (cmd != 'L' && cmd != 'R' && cmd != 'A') {
                throw new IllegalArgumentException("Comando invalido: " + cmd);
            }
        }
        for (int i = 0; i < comandos.length(); i++) {
            switch (comandos.charAt(i)) {
                case 'L' -> direcao = direcao.girarEsquerda();
                case 'R' -> direcao = direcao.girarDireita();
                case 'A' -> {
                    x += direcao.dx;
                    y += direcao.dy;
                }
            }
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Direcao getDirecao() {
        return direcao;
    }
}
