import java.util.*;

public class Quiz {

    private String userName;
    private QuestionBank questionBank;
    private ArrayList<Questions> questions;
    private ArrayList<UserAnswer> userAnswers;
    private Scanner sc;

    public Quiz(String userName) {
        this.userName = userName;
        sc = new Scanner(System.in);

        questionBank = new QuestionBank();
        questionBank.shuffleQuestions();

        questions = questionBank.getQuestions();

        userAnswers = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            userAnswers.add(new UserAnswer());
        }
    }

    public void startQuiz() {

        int current = 0;

        while (true) {

            Questions q = questions.get(current);

            System.out.println("\n================================");
            System.out.println("Question " + (current + 1) + "/" + questions.size());
            System.out.println("================================");

            q.displayQuestion();

            UserAnswer ua = userAnswers.get(current);

            if (ua.isAnswered()) {
                System.out.println("Previous Answer : " + ua.getSelectedOption());
            }

            System.out.println("\n1. Submit Answer");
            System.out.println("2. Next Question");
            System.out.println("3. Previous Question");
            System.out.println("4. Skip Question");
            System.out.println("5. Finish Quiz");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Option (1-4): ");

                    int option = sc.nextInt();

                    if (option >= 1 && option <= 4) {

                        ua.setSelectedOption(option);
                        ua.setAnswered(true);
                        ua.setSkipped(false);

                        System.out.println("Answer Saved.");

                    } else {

                        System.out.println("Invalid Option.");

                    }

                    break;

                case 2:

                    if (current < questions.size() - 1)
                        current++;
                    else
                        System.out.println("Already Last Question.");

                    break;

                case 3:

                    if (current > 0)
                        current--;
                    else
                        System.out.println("Already First Question.");

                    break;

                case 4:

                    ua.setSkipped(true);
                    ua.setAnswered(false);
                    ua.setSelectedOption(-1);

                    if (current < questions.size() - 1)
                        current++;

                    break;

                case 5:

                    int correct = 0;
                    int wrong = 0;
                    int skipped = 0;

                    for (int i = 0; i < questions.size(); i++) {

                        Questions qu = questions.get(i);
                        UserAnswer ans = userAnswers.get(i);

                        if (ans.isSkipped() || !ans.isAnswered()) {

                            skipped++;

                        } else if (ans.getSelectedOption()
                                == qu.getCorrectAnswer()) {

                            correct++;

                        } else {

                            wrong++;

                        }

                    }

                    Result result = new Result(
                            userName,
                            questions.size(),
                            correct,
                            wrong,
                            skipped);

                    result.displayResult();

                    showReview();

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

    private void showReview() {
                System.out.println("\n========================================");
        System.out.println("           ANSWER REVIEW");
        System.out.println("========================================");

        for (int i = 0; i < questions.size(); i++) {

            Questions q = questions.get(i);
            UserAnswer ua = userAnswers.get(i);

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(q.getQuestion());

            String[] options = q.getOptions();

            if (ua.isAnswered()) {

                System.out.println("Your Answer    : "
                        + options[ua.getSelectedOption() - 1]);

            } else {

                System.out.println("Your Answer    : Not Attempted");

            }

            System.out.println("Correct Answer : "
                    + options[q.getCorrectAnswer() - 1]);

            if (ua.isAnswered()
                    && ua.getSelectedOption() == q.getCorrectAnswer()) {

                System.out.println("Status         : Correct");

            } else {

                System.out.println("Status         : Wrong");

            }

            System.out.println("----------------------------------------");

        }

        System.out.println("\n=========== THANK YOU ===========");
        System.out.println("Thank you for attempting the quiz!");
        System.out.println("=================================");

    }

}