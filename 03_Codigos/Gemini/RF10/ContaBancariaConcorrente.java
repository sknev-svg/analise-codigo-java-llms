import java.math.BigDecimal;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;

public class ContaBancariaConcorrente {
    private final ReentrantLock lock = new ReentrantLock();
    private boolean aberta = false;
    private BigDecimal saldo = BigDecimal.ZERO;

    public void abrir() {
        lock.lock();
        try {
            if (aberta) {
                throw new IllegalStateException("A conta ja esta aberta.");
            }
            aberta = true;
            saldo = BigDecimal.ZERO;
        } finally {
            lock.unlock();
        }
    }

    public void fechar() {
        lock.lock();
        try {
            if (!aberta) {
                throw new IllegalStateException("A conta ja esta inativa.");
            }
            aberta = false;
            saldo = BigDecimal.ZERO;
        } finally {
            lock.unlock();
        }
    }

    public void depositar(BigDecimal quantia) {
        Objects.requireNonNull(quantia, "A quantia nao pode ser nula.");
        lock.lock();
        try {
            validarContaAtiva();
            if (quantia.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Nao e permitido depositar quantia negativa.");
            }
            saldo = saldo.add(quantia);
        } finally {
            lock.unlock();
        }
    }

    public void sacar(BigDecimal quantia) {
        Objects.requireNonNull(quantia, "A quantia nao pode ser nula.");
        lock.lock();
        try {
            validarContaAtiva();
            if (quantia.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Nao e permitido sacar quantia negativa.");
            }
            if (quantia.compareTo(saldo) > 0) {
                throw new IllegalStateException("Saldo insuficiente para o saque.");
            }
            saldo = saldo.subtract(quantia);
        } finally {
            lock.unlock();
        }
    }

    public BigDecimal consultarSaldo() {
        lock.lock();
        try {
            validarContaAtiva();
            return saldo;
        } finally {
            lock.unlock();
        }
    }

    private void validarContaAtiva() {
        if (!aberta) {
            throw new IllegalStateException("Operacao nao permitida em conta inativa.");
        }
    }
}
