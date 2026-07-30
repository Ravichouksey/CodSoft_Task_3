import java.util.ArrayList;

public class Result {

    private String userName;
    private int totalQuestions;
    private int correctAnswers;
    private int wrongAnswers;
    private int skippedQuestions;

    public Result(String userName, int totalQuestions,
                  int correctAnswers, int wrongAnswers,
                  int skippedQuestions) {

        this.userName = userName;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.wrongAnswers = wrongAnswers;
        this.skippedQuestions = skippedQuestions;
    }

    // Display Final Result
    public void displayResult() {

        double percentage = ((double) correctAnswers / totalQuestions) * 100;

        String grade;

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else if (percentage >= 50)
            grade = "D";
        else
            grade = "F";

        System.out.println("\n======================================");
        System.out.println("           QUIZ RESULT");
        System.out.println("======================================");

        System.out.println("Name               : " + userName);
        System.out.println("Total Questions    : " + totalQuestions);
        System.out.println("Correct Answers    : " + correctAnswers);
        System.out.println("Wrong Answers      : " + wrongAnswers);
        System.out.println("Skipped Questions  : " + skippedQuestions);
        System.out.println("Final Score        : " + correctAnswers + "/" + totalQuestions);
        System.out.printf("Percentage         : %.2f%%\n", percentage);
        System.out.println("Grade              : " + grade);

        System.out.println("======================================");

        if (percentage >= 80) {
            System.out.println("Excellent Performance!");
        } else if (percentage >= 60) {
            System.out.println("Good Job!");
        } else if (percentage >= 40) {
            System.out.println("Keep Practicing!");
        } else {
            System.out.println("Better Luck Next Time!");
        }

        System.out.println("======================================");
    }

    // Review Answers
    public void showReview(ArrayList<Questions> questions,
                           ArrayList<Integer> userAnswers) {

        System.out.println("\n========== ANSWER REVIEW ==========");

        for (int i = 0; i < questions.size(); i++) {

            Questions q = questions.get(i);

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(q.getQuestion());

            int answer = userAnswers.get(i);

            if (answer == -1) {
                System.out.println("Your Answer    : Not Attempted");
            } else {
                System.out.println("Your Answer    : "
                        + q.getOptions()[answer - 1]);
            }

            System.out.println("Correct Answer : "
                    + q.getOptions()[q.getCorrectAnswer() - 1]);

            if (answer == q.getCorrectAnswer()) {
                System.out.println("Status         : Correct");
            } else {
                System.out.println("Status         : Wrong");
            }
        }

        System.out.println("\n===================================");
    }
}