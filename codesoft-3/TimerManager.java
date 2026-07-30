import java.util.Timer;
import java.util.TimerTask;

public class TimerManager {

    private Timer timer;
    private int timeLeft;
    private boolean timeUp;

    // Constructor
    public TimerManager(int seconds) {
        this.timeLeft = seconds;
        this.timeUp = false;
    }

    // Start Timer
    public void startTimer() {

        timer = new Timer();

        timer.scheduleAtFixedRate(new TimerTask() {

            @Override
            public void run() {

                if (timeLeft > 0) {
                    System.out.println("Time Left : " + timeLeft + " sec");
                    timeLeft--;
                } else {
                    System.out.println("\n⏰ Time's Up!");
                    timeUp = true;
                    timer.cancel();
                }

            }

        }, 0, 1000);

    }

    // Stop Timer
    public void stopTimer() {

        if (timer != null) {
            timer.cancel();
        }

    }

    // Check if Time is Over
    public boolean isTimeUp() {
        return timeUp;
    }

    // Get Remaining Time
    public int getTimeLeft() {
        return timeLeft;
    }

}