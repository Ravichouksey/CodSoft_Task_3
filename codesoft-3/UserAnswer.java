public class UserAnswer {

    // Instance Variables
    private int selectedOption;
    private boolean answered;
    private boolean skipped;
    private boolean timeOut;
    private int timeTaken;

    // Default Constructor
    public UserAnswer() {
        selectedOption = -1;     // -1 means no answer selected
        answered = false;
        skipped = false;
        timeOut = false;
        timeTaken = 0;
    }

    // Parameterized Constructor
    public UserAnswer(int selectedOption, boolean answered,
                      boolean skipped, boolean timeOut,
                      int timeTaken) {

        this.selectedOption = selectedOption;
        this.answered = answered;
        this.skipped = skipped;
        this.timeOut = timeOut;
        this.timeTaken = timeTaken;
    }

    // Getter Methods

    public int getSelectedOption() {
        return selectedOption;
    }

    public boolean isAnswered() {
        return answered;
    }

    public boolean isSkipped() {
        return skipped;
    }

    public boolean isTimeOut() {
        return timeOut;
    }

    public int getTimeTaken() {
        return timeTaken;
    }

    // Setter Methods

    public void setSelectedOption(int selectedOption) {
        this.selectedOption = selectedOption;
    }

    public void setAnswered(boolean answered) {
        this.answered = answered;
    }

    public void setSkipped(boolean skipped) {
        this.skipped = skipped;
    }

    public void setTimeOut(boolean timeOut) {
        this.timeOut = timeOut;
    }

    public void setTimeTaken(int timeTaken) {
        this.timeTaken = timeTaken;
    }

    // Display User Answer Details
    public void displayAnswer() {

        System.out.println("Selected Option : " + selectedOption);
        System.out.println("Answered        : " + answered);
        System.out.println("Skipped         : " + skipped);
        System.out.println("Time Out        : " + timeOut);
        System.out.println("Time Taken      : " + timeTaken + " sec");
    }
}