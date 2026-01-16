

public class Main {
    public static void main(String[] args) throws InterruptedException {


        AirportTerminal terminal = new AirportTerminal();

        int numberOfPassangers = 10;
        int usesPerPassanger = 500;

        Thread[] threads = new Thread[numberOfPassangers];

        for (int i = 0; i < numberOfPassangers; i++) {
            threads[i] = new Thread(new Passanger(terminal, usesPerPassanger));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Celkovy pocet odbavenych cestujicich: " + terminal.getProcessedPassengers());

    }
}