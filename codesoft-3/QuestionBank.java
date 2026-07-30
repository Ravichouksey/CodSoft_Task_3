import java.util.ArrayList;
import java.util.Collections;

public class QuestionBank {

    private ArrayList<Questions> questions;

    // Constructor
    public QuestionBank() {

        questions = new ArrayList<>();

        loadQuestions();
    }

    // Load Questions
    private void loadQuestions() {

        questions.add(new Questions(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"extends", "implements", "inherit", "super"},
                1));

        questions.add(new Questions(
                "Which method is the entry point of a Java program?",
                new String[]{"start()", "main()", "run()", "execute()"},
                2));

        questions.add(new Questions(
                "Which of the following is not a Java primitive data type?",
                new String[]{"int", "float", "String", "char"},
                3));

        questions.add(new Questions(
                "Which keyword is used to create an object?",
                new String[]{"class", "new", "create", "object"},
                2));

        questions.add(new Questions(
                "Java is a ______ language.",
                new String[]{"Procedure Oriented", "Object-Oriented", "Assembly", "Machine"},
                2));

        questions.add(new Questions(
                "Which operator is used to compare two values?",
                new String[]{"=", "==", "!=", "+"},
                2));

        questions.add(new Questions(
                "Which loop executes at least one time?",
                new String[]{"for", "while", "do-while", "foreach"},
                3));

        questions.add(new Questions(
                "Which package is imported automatically in Java?",
                new String[]{"java.util", "java.io", "java.lang", "java.awt"},
                3));

        questions.add(new Questions(
                "Which keyword is used to stop inheritance?",
                new String[]{"static", "const", "final", "private"},
                3));

        questions.add(new Questions(
                "Which exception occurs when dividing by zero?",
                new String[]{"IOException", "ArithmeticException", "NullPointerException", "ClassNotFoundException"},
                2));
    }

    // Return All Questions
    public ArrayList<Questions> getQuestions() {
        return questions;
    }

    // Shuffle Questions
    public void shuffleQuestions() {
        Collections.shuffle(questions);
    }

    // Get Total Questions
    public int getTotalQuestions() {
        return questions.size();
    }
}
