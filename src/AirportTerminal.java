import java.util.concurrent.locks.ReentrantLock;

public class AirportTerminal {

    private int processedPassengers = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void useTerminal() {
        lock.lock();
        try {
            processedPassengers++;
        } finally {
            lock.unlock();
        }
    }

    public int getProcessedPassengers() {
        return processedPassengers;
    }
}