import javax.swing.*;
import java.awt.*;

// Main Class
public class QuizApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizFrame());
    }
}

// UI Class
class QuizFrame extends JFrame {

    private JLabel questionLabel, timerLabel;
    private JRadioButton option1, option2, option3, option4;
    private JButton nextBtn;
    private ButtonGroup group;

    private QuizService service;

    public QuizFrame() {
        setTitle("Quiz App");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1));

        questionLabel = new JLabel("Question");
        timerLabel = new JLabel("Time: 10");

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        nextBtn = new JButton("Next");

        service = new QuizService();

        nextBtn.addActionListener(e -> {
            service.checkAnswer(getSelectedOption());
            service.nextQuestion(this);
        });

        add(timerLabel);
        add(questionLabel);
        add(option1);
        add(option2);
        add(option3);
        add(option4);
        add(nextBtn);

        service.startQuiz(this);

        setVisible(true);
    }

    public void setQuestion(String q, String[] options) {
        questionLabel.setText(q);
        option1.setText(options[0]);
        option2.setText(options[1]);
        option3.setText(options[2]);
        option4.setText(options[3]);
        group.clearSelection();
    }

    public String getSelectedOption() {
        if (option1.isSelected()) return option1.getText();
        if (option2.isSelected()) return option2.getText();
        if (option3.isSelected()) return option3.getText();
        if (option4.isSelected()) return option4.getText();
        return "";
    }

    public void updateTimer(int time) {
        timerLabel.setText("Time: " + time);
    }

    public void showResult(int score) {
        JOptionPane.showMessageDialog(this, "Your Score: " + score);
        System.exit(0);
    }
}

// Service Class (Logic Layer)
class QuizService {

    private int index = 0;
    private int score = 0;
    private int time = 10;
    private boolean running = true;

    private String[][] questions = {
        {"Capital of India?", "Delhi", "Mumbai", "Chennai", "Kolkata", "Delhi"},
        {"2 + 2 = ?", "3", "4", "5", "6", "4"},
        {"Java is?", "Language", "Car", "Animal", "Food", "Language"}
    };

    public void startQuiz(QuizFrame frame) {
        loadQuestion(frame);
        startTimer(frame);
    }

    private void loadQuestion(QuizFrame frame) {
        if (index < questions.length) {
            frame.setQuestion(
                questions[index][0],
                new String[]{
                    questions[index][1],
                    questions[index][2],
                    questions[index][3],
                    questions[index][4]
                }
            );
            time = 10;
        } else {
            frame.showResult(score);
        }
    }

    public void checkAnswer(String answer) {
        if (answer.equals(questions[index][5])) {
            score++;
        }
    }

    public void nextQuestion(QuizFrame frame) {
        index++;
        loadQuestion(frame);
    }

    private void startTimer(QuizFrame frame) {
        Thread timerThread = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                time--;

                int currentTime = time;
                SwingUtilities.invokeLater(() -> {
                    frame.updateTimer(currentTime);
                });

                if (time <= 0) {
                    index++;
                    SwingUtilities.invokeLater(() -> loadQuestion(frame));
                }
            }
        });

        timerThread.start();
    }
}