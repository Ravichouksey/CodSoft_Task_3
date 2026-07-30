import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("     QUIZ APPLICATION WITH TIMER");
        System.out.println("======================================");

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name + "!");
        System.out.println("Best of Luck for the Quiz!\n");

        Quiz quiz = new Quiz(name);
        quiz.startQuiz();

        sc.close();
    }
}