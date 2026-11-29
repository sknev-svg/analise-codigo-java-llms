public class BankAccount {
    private boolean active;
    private long balance;

    public synchronized void open() {
        if (active) {
            throw new IllegalStateException(
                    "Account already open");
        }

        balance = 0;
        active = true;
    }

    public synchronized void close() {
        requireActive();
        active = false;
        balance = 0;
    }

    public synchronized void deposit(long amount) {
        requireActive();
        requireNonNegative(amount);
        balance = Math.addExact(balance, amount);
    }

    public synchronized void withdraw(long amount) {
        requireActive();
        requireNonNegative(amount);

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient funds");
        }

        balance -= amount;
    }

    public synchronized long getBalance() {
        requireActive();
        return balance;
    }

    private void requireActive() {
        if (!active) {
            throw new IllegalStateException(
                    "Account is inactive");
        }
    }

    private void requireNonNegative(long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Negative amount");
        }
    }
}
