import java.util.Objects;

public final class SimuladorRobo {
    public enum Direcao { NORTE, LESTE, SUL, OESTE }

    private int x;
    private int y;
    private Direcao direcao;

    public SimuladorRobo(int x, int y, Direcao direcao) {
        this.x = x;
        this.y = y;
        this.direcao = Objects.requireNonNull(direcao, "direcao");
    }

    public void executar(String comandos) {
        Objects.requireNonNull(comandos, "comandos");
        int nx = x;
        int ny = y;
        int d = direcao.ordinal();
        for (int i = 0; i < comandos.length(); i++) {
            char c = comandos.charAt(i);
            switch (c) {
                case 'L':
                    d = (d + 3) % 4;
                    break;
                case 'R':
                    d = (d + 1) % 4;
                    break;
                case 'A':
                    switch (d) {
                        case 0:
                            ny = Math.incrementExact(ny);
                            break;
                        case 1:
                            nx = Math.incrementExact(nx);
                            break;
                        case 2:
                            ny = Math.decrementExact(ny);
                            break;
                        default:
                            nx = Math.decrementExact(nx);
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Comando inválido: " + c);
            }
        }
        this.x = nx;
        this.y = ny;
        this.direcao = Direcao.values()[d];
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
