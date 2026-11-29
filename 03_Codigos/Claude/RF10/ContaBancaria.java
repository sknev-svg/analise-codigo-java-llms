import java.math.BigDecimal;
import java.util.Objects;

public final class ContaBancaria {
    private boolean ativa = false;
    private BigDecimal saldo = BigDecimal.ZERO;

    public synchronized void abrir() {
        if (ativa) {
            throw new IllegalStateException("A conta já está aberta.");
        }
        ativa = true;
        saldo = BigDecimal.ZERO;
    }

    public synchronized void fechar() {
        verificarAtiva();
        ativa = false;
        saldo = BigDecimal.ZERO;
    }

    public synchronized void depositar(BigDecimal quantia) {
        verificarAtiva();
        verificarQuantia(quantia);
        saldo = saldo.add(quantia);
    }

    public synchronized void sacar(BigDecimal quantia) {
        verificarAtiva();
        verificarQuantia(quantia);
        if (quantia.compareTo(saldo) > 0) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        saldo = saldo.subtract(quantia);
    }

    public synchronized BigDecimal saldo() {
        verificarAtiva();
        return saldo;
    }

    public synchronized boolean estaAtiva() {
        return ativa;
    }

    private void verificarAtiva() {
        if (!ativa) {
            throw new IllegalStateException("A conta não está ativa.");
        }
    }

    private static void verificarQuantia(BigDecimal quantia) {
        Objects.requireNonNull(quantia, "quantia");
        if (quantia.signum() < 0) {
            throw new IllegalArgumentException("A quantia não pode ser negativa.");
        }
    }
}
