public class Main {
    public static void main(String[] args) {

        LogGUI logGUI = new LogGUI();
        ClockGUI clock = new ClockGUI(logGUI);
        Thread clockThread = new Thread(clock);
        clockThread.start();
    }
}