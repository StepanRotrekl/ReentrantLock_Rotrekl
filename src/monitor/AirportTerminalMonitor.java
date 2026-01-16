package monitor;

public class AirportTerminalMonitor {

    private int processedPassengers = 0;

    public synchronized void useTerminal() {
        processedPassengers++;
    }

    public synchronized int getProcessedPassengers() {
        return processedPassengers;
    }
}