package monitor;

public class PassangerMonitor implements Runnable {

    private final AirportTerminalMonitor terminal;
    private final int uses;

    public PassangerMonitor(AirportTerminalMonitor terminal, int uses) {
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
