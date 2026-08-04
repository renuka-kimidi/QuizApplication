import java.util.ArrayList;

public class QuizData {

    public static ArrayList<QuizQuestion> getQuestions() {

        ArrayList<QuizQuestion> questions = new ArrayList<>();

        questions.add(new QuizQuestion(
                "Which language is platform independent?",
                new String[]{"Java", "C", "C++", "Python"},
                0));

        questions.add(new QuizQuestion(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"this", "super", "extends", "implements"},
                2));

        questions.add(new QuizQuestion(
                "Which company developed Java?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"},
                1));

        questions.add(new QuizQuestion(
                "Which method is the entry point of a Java program?",
                new String[]{"start()", "main()", "run()", "init()"},
                1));

        questions.add(new QuizQuestion(
                "Which package contains the Scanner class?",
                new String[]{"java.io", "java.lang", "java.util", "java.sql"},
                2));

        return questions;
    }
}