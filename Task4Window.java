import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Task4Window provides the UI and logic for the circle area and circumference
 * calculation challenge in Shapeville.
 */
public class Task4Window extends JFrame {
    private static final Color BACKGROUND_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final Color TIMER_NORMAL_COLOR = Color.BLACK;
    private static final Color TIMER_WARNING_COLOR = Color.RED;
    private static final Color SUCCESS_COLOR = new Color(0, 153, 0);
    private static final Color ERROR_COLOR = new Color(204, 0, 0);
    private static final Color BUTTON_COLOR = new Color(230, 230, 230);
    private static final double PI = 3.14;
    private static final Random RANDOM = new Random();

    private final KS2GameWindow ks2Window;
    private JComboBox<String> calculationSelector;
    private JLabel valueLabel;
    private JTextField answerField;
    private JButton submitButton;
    private JLabel timerLabel;
    private JLabel resultLabel;
    private JLabel circleImageLabel;
    private JLabel scoreLabel;

    private int attempts = 0;
    private int currentValue;
    private boolean isRadius;
    private double correctAnswer;
    private Timer timer;
    private int secondsLeft = 180;
    private int score = 0;
    private boolean practicedAreaRadius;
    private boolean practicedAreaDiameter;
    private boolean practicedCircumferenceRadius;
    private boolean practicedCircumferenceDiameter;
    private boolean sessionApplied;

    public Task4Window(KS2GameWindow ks2Window) {
        this.ks2Window = ks2Window;
        setTitle("KS2 - Task 4: Area and Circumference Calculation of Circle");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        add(createTopPanel(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(BACKGROUND_COLOR);
        topPanel.setPreferredSize(new Dimension(900, 60));

        JLabel titleLabel = new JLabel("Circle Area and Circumference Calculation Challenge!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        topPanel.add(titleLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(TEXT_COLOR);
        topPanel.add(scoreLabel);
        return topPanel;
    }

    private JScrollPane createMainPanel() {
        String[] calculations = { "Area", "Circumference" };
        calculationSelector = new JComboBox<>(calculations);
        calculationSelector.setFont(new Font("Arial", Font.PLAIN, 16));
        calculationSelector.addActionListener(e -> startNewCalculation());

        valueLabel = new JLabel();
        valueLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        answerField = new JTextField(10);
        answerField.setFont(new Font("Arial", Font.PLAIN, 16));

        submitButton = new JButton("Submit Answer");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(BUTTON_COLOR);
        submitButton.addActionListener(e -> checkAnswer());

        timerLabel = new JLabel("Time left: 3:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(TIMER_NORMAL_COLOR);

        resultLabel = new JLabel();
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        circleImageLabel = new JLabel();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        addComponentWithSpacing(mainPanel, new JLabel("Select calculation type:"));
        addComponentWithSpacing(mainPanel, calculationSelector);
        addComponentWithSpacing(mainPanel, valueLabel);
        addComponentWithSpacing(mainPanel, new JLabel("Enter the result:"));
        addComponentWithSpacing(mainPanel, answerField);
        addComponentWithSpacing(mainPanel, submitButton);
        addComponentWithSpacing(mainPanel, timerLabel);
        addComponentWithSpacing(mainPanel, resultLabel);
        addComponentWithSpacing(mainPanel, circleImageLabel);

        return new JScrollPane(mainPanel);
    }

    private JPanel createBottomPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        buttonPanel.add(createHomeButton());
        return buttonPanel;
    }

    private void addComponentWithSpacing(JPanel panel, Component component) {
        panel.add(component);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    private void startNewCalculation() {
        if (timer != null) {
            timer.cancel();
        }
        attempts = 0;
        resultLabel.setText("");
        resultLabel.setForeground(TEXT_COLOR);
        generateRandomValue();
        calculateCorrectAnswer();
        displayCircleImage();
        startTimer();
        submitButton.setEnabled(true);
        answerField.setText("");
    }

    private void generateRandomValue() {
        currentValue = RANDOM.nextInt(20) + 1;
        isRadius = RANDOM.nextBoolean();
        valueLabel.setText((isRadius ? "Radius: " : "Diameter: ") + currentValue + " cm");
    }

    private void calculateCorrectAnswer() {
        String calculationType = (String) calculationSelector.getSelectedItem();
        if ("Area".equals(calculationType)) {
            correctAnswer = isRadius ? PI * currentValue * currentValue : PI * Math.pow(currentValue / 2.0, 2);
        } else {
            correctAnswer = isRadius ? 2 * PI * currentValue : PI * currentValue;
        }
    }

    private void displayCircleImage() {
        try {
            circleImageLabel.setText("");
            circleImageLabel.setIcon(ResourceUtils.loadScaledIcon("/resources/shapes/circle.png", 300, 300));
        } catch (Exception e) {
            circleImageLabel.setIcon(null);
            circleImageLabel.setText("Error loading circle image");
        }

        String calculationType = (String) calculationSelector.getSelectedItem();
        String formula;
        String substitutedValues;
        if ("Area".equals(calculationType)) {
            if (isRadius) {
                formula = "A = pi * r^2";
                substitutedValues = "A = " + PI + " * " + currentValue + "^2";
                practicedAreaRadius = true;
            } else {
                formula = "A = pi * (d/2)^2";
                substitutedValues = "A = " + PI + " * (" + currentValue + "/2)^2";
                practicedAreaDiameter = true;
            }
        } else if (isRadius) {
            formula = "C = 2 * pi * r";
            substitutedValues = "C = 2 * " + PI + " * " + currentValue;
            practicedCircumferenceRadius = true;
        } else {
            formula = "C = pi * d";
            substitutedValues = "C = " + PI + " * " + currentValue;
            practicedCircumferenceDiameter = true;
        }
        resultLabel.setText("Formula: " + formula + ", Substituted values: " + substitutedValues);
    }

    private void startTimer() {
        secondsLeft = 180;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (secondsLeft > 0) {
                        secondsLeft--;
                        int minutes = secondsLeft / 60;
                        int seconds = secondsLeft % 60;
                        timerLabel.setText("Time left: " + minutes + ":" + (seconds < 10 ? "0" : "") + seconds);
                        timerLabel.setForeground(secondsLeft <= 30 ? TIMER_WARNING_COLOR : TIMER_NORMAL_COLOR);
                    } else {
                        timer.cancel();
                        showResult(false);
                    }
                });
            }
        }, 0, 1000);
    }

    private void checkAnswer() {
        try {
            double userAnswer = Double.parseDouble(answerField.getText().trim());
            if (Math.abs(userAnswer - correctAnswer) < 0.01) {
                int points = calculatePoints();
                score += points;
                scoreLabel.setText("Score: " + score);
                resultLabel.setText("Correct! +" + points + " points");
                resultLabel.setForeground(SUCCESS_COLOR);
                submitButton.setEnabled(false);
            } else {
                attempts++;
                if (attempts >= 3) {
                    resultLabel.setText("Wrong! Correct answer: " + correctAnswer);
                    resultLabel.setForeground(ERROR_COLOR);
                } else {
                    resultLabel.setText("Wrong! You have " + (3 - attempts) + " attempts left.");
                    resultLabel.setForeground(ERROR_COLOR);
                }
            }
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number.");
            resultLabel.setForeground(ERROR_COLOR);
        }
    }

    private int calculatePoints() {
        return switch (attempts) {
            case 0 -> 6;
            case 1 -> 4;
            case 2 -> 2;
            default -> 0;
        };
    }

    private JButton createHomeButton() {
        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(BUTTON_COLOR);
        homeButton.addActionListener(e -> {
            applySessionResults();
            ks2Window.setVisible(true);
            dispose();
        });
        return homeButton;
    }

    private void showResult(boolean isCorrect) {
        String message = isCorrect ? "Correct! Your final score is: " + score : "Time's up! Your final score is: " + score;
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        applySessionResults();
        ks2Window.setVisible(true);
        dispose();
    }

    private void applySessionResults() {
        if (sessionApplied) {
            return;
        }
        sessionApplied = true;
        if (timer != null) {
            timer.cancel();
        }
        if (score > 0) {
            ks2Window.getMainPage().updateScore(score);
        }
        if (practicedAreaRadius || practicedAreaDiameter || practicedCircumferenceRadius || practicedCircumferenceDiameter) {
            ks2Window.getMainPage().incrementProgress();
        }
    }
}