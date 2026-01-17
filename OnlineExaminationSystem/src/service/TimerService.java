package service;
public class TimerService {
    private int seconds;
    private boolean timeUp;
    private Thread timerThread;
    public TimerService(int seconds) {
        this.seconds = seconds;
        this.timeUp = false;
    }
    public void startTimer() {
        timeUp = false;
        timerThread = new Thread(() -> {
            try {
                while (seconds > 0) {
                    Thread.sleep(1000);
                    seconds--;
                }
                timeUp = true;
            } catch (InterruptedException e) {
            }
        });
        timerThread.start();
    }
    public boolean isTimeUp() {
        return timeUp;
    }
    public void stopTimer() {
        if (timerThread != null) {
            timerThread.interrupt();
        }
    }
}
