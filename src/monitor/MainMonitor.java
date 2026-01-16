package monitor;

public class MainMonitor {
    public static void main(String[] args) throws InterruptedException {
        AirportTerminalMonitor terminal = new AirportTerminalMonitor();

        int numberOfPassangers = 10;
        int usesPerPassanger = 500;

        Thread[] threads = new Thread[numberOfPassangers];

        for (int i = 0; i < numberOfPassangers; i++) {
            threads[i] = new Thread(new PassangerMonitor(terminal, usesPerPassanger));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Celkovy pocet odbavenych cestujicich: " + terminal.getProcessedPassengers());
    }

}
