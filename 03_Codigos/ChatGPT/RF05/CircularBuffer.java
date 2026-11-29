import java.util.Arrays;
import java.util.NoSuchElementException;

public class CircularBuffer<T> {
    private final Object[] buffer;
    private int head;
    private int size;

    public CircularBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Invalid capacity");
        }

        buffer = new Object[capacity];
    }

    public void write(T item) {
        if (size == buffer.length) {
            throw new IllegalStateException("Buffer is full");
        }

        int tail = (int) (((long) head + size) % buffer.length);
        buffer[tail] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T read() {
        if (size == 0) {
            throw new NoSuchElementException("Buffer is empty");
        }

        T item = (T) buffer[head];
        buffer[head] = null;
        head = (head + 1) % buffer.length;
        size--;

        return item;
    }

    public void overwrite(T item) {
        if (size == buffer.length) {
            buffer[head] = item;
            head = (head + 1) % buffer.length;
        } else {
            write(item);
        }
    }

    public void clear() {
        Arrays.fill(buffer, null);
        head = 0;
        size = 0;
    }
}
