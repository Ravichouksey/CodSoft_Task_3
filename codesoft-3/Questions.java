public class Questions {

    // Instance Variables
    private String question;
    private String[] options;
    private int correctAnswer;

    // Parameterized Constructor
    public Questions(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Getter for Question
    public String getQuestion() {
        return question;
    }

    // Getter for Options
    public String[] getOptions() {
        return options;
    }

    // Getter for Correct Answer
    public int getCorrectAnswer() {
        return correctAnswer;
    }

    // Display Question
    public void displayQuestion() {

        System.out.println("\n---------------------------------------");
        System.out.println(question);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.println("---------------------------------------");
    }
}