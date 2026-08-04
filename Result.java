import java.awt.*;
import javax.swing.*;

public class Result extends JFrame {

    public Result(int score, int totalQuestions) {

        setTitle("Quiz Result");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        int correct = score;
        int wrong = totalQuestions - score;
        double percentage = (score * 100.0) / totalQuestions;

        JLabel title = new JLabel("Quiz Completed!", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel correctLabel = new JLabel("Correct Answers : " + correct, SwingConstants.CENTER);
        JLabel wrongLabel = new JLabel("Wrong Answers : " + wrong, SwingConstants.CENTER);
        JLabel scoreLabel = new JLabel("Score : " + score + " / " + totalQuestions, SwingConstants.CENTER);
        JLabel percentageLabel = new JLabel(
                String.format("Percentage : %.2f%%", percentage),
                SwingConstants.CENTER);

        JButton exitButton = new JButton("Exit");

        exitButton.addActionListener(e -> System.exit(0));

        add(title);
        add(correctLabel);
        add(wrongLabel);
        add(scoreLabel);
        add(percentageLabel);
        add(exitButton);

        setVisible(true);
    }
}