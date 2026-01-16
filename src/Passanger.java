public class Passanger implements Runnable {

    private final AirportTerminal terminal;

    private final int uses;

    public Passanger(AirportTerminal terminal, int uses) {
        this.terminal = terminal;
        this.uses = uses;
    }


    @Override
    public void run() {
        for (int i = 0; i < uses; i++) {

            terminal.useTerminal();
        }

    }
}
