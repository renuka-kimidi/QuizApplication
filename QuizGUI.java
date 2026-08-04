import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class QuizGUI extends JFrame {

    private ArrayList<QuizQuestion> questions;
    private int currentQuestion = 0;
    private int score = 0;
    private int timeLeft = 15;

    private JLabel questionLabel;
    private JLabel timerLabel;

    private JRadioButton option1, option2, option3, option4;
    private ButtonGroup group;
    private JButton nextButton;

    private Timer timer;

    public QuizGUI() {

        questions = QuizData.getQuestions();

        setTitle("Quiz Application with Timer");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Quiz Application", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(7, 1, 10, 10));

        timerLabel = new JLabel("Time Left: 15 sec");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));

        questionLabel = new JLabel();

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        centerPanel.add(timerLabel);
        centerPanel.add(questionLabel);
        centerPanel.add(option1);
        centerPanel.add(option2);
        centerPanel.add(option3);
        centerPanel.add(option4);

        add(centerPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        add(nextButton, BorderLayout.SOUTH);

        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkAnswer();
                currentQuestion++;

                if (currentQuestion < questions.size()) {
                    loadQuestion();
                } else {
                    timer.stop();
                    dispose();
                    new Result(score, questions.size());
                }
            }
        });

        loadQuestion();

        setVisible(true);
    }

    private void loadQuestion() {

        group.clearSelection();

        QuizQuestion q = questions.get(currentQuestion);

        questionLabel.setText("Q" + (currentQuestion + 1) + ". " + q.getQuestion());

        option1.setText(q.getOptions()[0]);
        option2.setText(q.getOptions()[1]);
        option3.setText(q.getOptions()[2]);
        option4.setText(q.getOptions()[3]);

        timeLeft = 15;
        timerLabel.setText("Time Left: 15 sec");

        if (timer != null)
            timer.stop();

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                timeLeft--;
                timerLabel.setText("Time Left: " + timeLeft + " sec");

                if (timeLeft <= 0) {

                    timer.stop();

                    currentQuestion++;

                    if (currentQuestion < questions.size()) {
                        loadQuestion();
                    } else {
                        dispose();
                        new Result(score, questions.size());
                    }
                }
            }
        });

        timer.start();
    }

    private void checkAnswer() {

        int selected = -1;

        if (option1.isSelected())
            selected = 0;
        else if (option2.isSelected())
            selected = 1;
        else if (option3.isSelected())
            selected = 2;
        else if (option4.isSelected())
            selected = 3;

        if (selected == questions.get(currentQuestion).getCorrectAnswer()) {
            score++;
        }
    }
}