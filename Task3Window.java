import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Task3Window provides the UI and logic for the "Area Calculation of Shapes"
 * challenge in Shapeville.
 * <p>
 * Users select a shape, receive random dimensions, and must calculate the area.
 * The game tracks attempts, score, and time, and provides feedback for each
 * answer.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Randomized values for Rectangle, Parallelogram, Triangle, and
 * Trapezium</li>
 * <li>Shape image display</li>
 * <li>Timer and scoring system</li>
 * <li>Integration with the KS2 game window and homepage</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * KS2GameWindow ks2Window = new KS2GameWindow(mainPage);
 * new Task3Window(ks2Window).setVisible(true);
 * </pre>
 */
public class Task3Window extends JFrame {
    private final KS2GameWindow ks2Window;
    private final String[] shapes = { "Rectangle", "Parallelogram", "Triangle", "Trapezium" };
    private JComboBox<String> shapeSelector;
    private JLabel valueLabel;
    private JTextField answerField;
    private JButton submitButton;
    private JLabel timerLabel;
    private JLabel resultLabel;
    private JLabel shapeImageLabel;
    private int attempts = 0;
    private int currentShapeIndex = -1;
    private int[] values;
    private double correctAnswer;
    private Timer timer;
    private int secondsLeft = 180; // 3 minutes
    private int score = 0;
    private JLabel scoreLabel;
    private boolean sessionApplied;

    // Color constants - color-blind friendly palette
    private static final Color BACKGROUND_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final Color TIMER_NORMAL_COLOR = Color.BLACK;
    private static final Color TIMER_WARNING_COLOR = Color.RED;
    private static final Color SUCCESS_COLOR = new Color(0, 153, 0); // Dark green, suitable for all color blindness
                                                                     // types
    private static final Color ERROR_COLOR = new Color(204, 0, 0); // Dark red, suitable for all color blindness types
    private static final Color BUTTON_COLOR = new Color(230, 230, 230);
    private static final Random RANDOM = new Random();

    /**
     * Constructs a Task3Window for the area calculation challenge.
     *
     * @param ks2Window the parent KS2 game window
     */
    public Task3Window(KS2GameWindow ks2Window) {
        this.ks2Window = ks2Window;
        setTitle("KS2 - Task 3: Area Calculation of Shapes");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        // Create top panel
        JPanel topPanel = new JPanel();
        topPanel.setBackground(BACKGROUND_COLOR);
        topPanel.setPreferredSize(new Dimension(900, 60));

        // Create title label
        JLabel titleLabel = new JLabel("Area Calculation Challenge!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        topPanel.add(titleLabel);

        // Create score label
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(TEXT_COLOR);
        topPanel.add(scoreLabel);

        // Create shape selector combo box
        shapeSelector = new JComboBox<>(shapes);
        shapeSelector.setFont(new Font("Arial", Font.PLAIN, 16));
        shapeSelector.addActionListener(e -> startNewShape());

        // Create label for displaying random values
        valueLabel = new JLabel();
        valueLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // Create answer input field and submit button
        answerField = new JTextField(10);
        answerField.setFont(new Font("Arial", Font.PLAIN, 16));

        submitButton = new JButton("Submit Answer");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(BUTTON_COLOR);
        submitButton.addActionListener(event -> checkAnswer());

        // Create timer label
        timerLabel = new JLabel("Time left: 3:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(TIMER_NORMAL_COLOR);

        // Create result label
        resultLabel = new JLabel();
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        // Create shape image label
        shapeImageLabel = new JLabel();

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        JButton homeButton = createHomeButton();
        buttonPanel.add(homeButton);

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add components to main panel
        addComponentWithSpacing(mainPanel, new JLabel("Select a shape:"));
        addComponentWithSpacing(mainPanel, shapeSelector);
        addComponentWithSpacing(mainPanel, valueLabel);
        addComponentWithSpacing(mainPanel, new JLabel("Enter the area:"));
        addComponentWithSpacing(mainPanel, answerField);
        addComponentWithSpacing(mainPanel, submitButton);
        addComponentWithSpacing(mainPanel, timerLabel);
        addComponentWithSpacing(mainPanel, resultLabel);
        addComponentWithSpacing(mainPanel, shapeImageLabel);

        // Add panels to window
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Adds a component to the panel with vertical spacing.
     *
     * @param panel     the panel to add to
     * @param component the component to add
     */
    private void addComponentWithSpacing(JPanel panel, Component component) {
        panel.add(component);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    /**
     * Starts a new shape challenge, resets attempts, timer, and UI components.
     */
    private void startNewShape() {
        if (timer != null) {
            timer.cancel();
        }
        attempts = 0;
        resultLabel.setText("");
        resultLabel.setForeground(TEXT_COLOR);
        currentShapeIndex = shapeSelector.getSelectedIndex();
        generateRandomValues();
        displayShapeImage();
        startTimer();

        // Reset button and text field state
        submitButton.setEnabled(true);
        submitButton.setBackground(BUTTON_COLOR);
        answerField.setText("");
    }

    /**
     * Displays the image corresponding to the selected shape.
     */
    private void displayShapeImage() {
        String imagePath = "";
        switch (shapes[currentShapeIndex]) {
            case "Rectangle":
                imagePath = "/resources/shapes/rectangle.png";
                break;
            case "Parallelogram":
                imagePath = "/resources/shapes/parallelogram.png";
                break;
            case "Triangle":
                imagePath = "/resources/shapes/triangle.png";
                break;
            case "Trapezium":
                imagePath = "/resources/shapes/trapezium.png";
                break;
        }

        try {
            shapeImageLabel.setText("");
            shapeImageLabel.setIcon(ResourceUtils.loadScaledIcon(imagePath, 300, 200));
        } catch (Exception e) {
            shapeImageLabel.setIcon(null);
            shapeImageLabel.setText("Error loading shape image");
        }
    }

    /**
     * Generates random values for the selected shape and calculates the correct
     * area.
     */
    private void generateRandomValues() {
        switch (shapes[currentShapeIndex]) {
            case "Rectangle":
                values = new int[2];
                values[0] = RANDOM.nextInt(20) + 1; // length
                values[1] = RANDOM.nextInt(20) + 1; // width
                valueLabel.setText("Length: " + values[0] + " cm, Width: " + values[1] + " cm");
                correctAnswer = values[0] * values[1];
                break;
            case "Parallelogram":
                values = new int[2];
                values[0] = RANDOM.nextInt(20) + 1; // base
                values[1] = RANDOM.nextInt(20) + 1; // height
                valueLabel.setText("Base: " + values[0] + " cm, Height: " + values[1] + " cm");
                correctAnswer = values[0] * values[1];
                break;
            case "Triangle":
                values = new int[2];
                values[0] = RANDOM.nextInt(20) + 1; // base
                values[1] = RANDOM.nextInt(20) + 1; // height
                valueLabel.setText("Base: " + values[0] + " cm, Height: " + values[1] + " cm");
                correctAnswer = 0.5 * values[0] * values[1];
                break;
            case "Trapezium":
                values = new int[3];
                values[0] = RANDOM.nextInt(20) + 1; // base1
                values[1] = RANDOM.nextInt(20) + 1; // base2
                values[2] = RANDOM.nextInt(20) + 1; // height
                valueLabel.setText(
                        "Base 1: " + values[0] + " cm, Base 2: " + values[1] + " cm, Height: " + values[2] + " cm");
                correctAnswer = 0.5 * (values[0] + values[1]) * values[2];
                break;
        }
    }

    /**
     * Starts the countdown timer for the current challenge.
     */
    private void startTimer() {
        secondsLeft = 180;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (secondsLeft > 0) {
                    secondsLeft--;
                    int minutes = secondsLeft / 60;
                    int secs = secondsLeft % 60;
                    timerLabel.setText("Time left: " + minutes + ":" + (secs < 10 ? "0" : "") + secs);

                    // Change color to warn when less than 30 seconds left
                    if (secondsLeft <= 30) {
                        timerLabel.setForeground(TIMER_WARNING_COLOR);
                    } else {
                        timerLabel.setForeground(TIMER_NORMAL_COLOR);
                    }
                } else {
                    timer.cancel();
                    showResult(false);
                }
            }
        }, 0, 1000);
    }

    /**
     * Checks the user's answer, updates score and feedback, and handles attempts.
     */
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

    /**
     * Calculates points based on the number of attempts.
     *
     * @return points earned for the current question
     */
    private int calculatePoints() {
        return switch (attempts) {
            case 0 -> 6;
            case 1 -> 4;
            case 2 -> 2;
            default -> 0;
        };
    }

    /**
     * Creates the Home button, which returns to the KS2 window.
     *
     * @return the Home button
     */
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

    /**
     * Shows the result dialog and returns to the KS2 window.
     *
     * @param isCorrect true if the answer was correct, false if time ran out
     */
    private void showResult(boolean isCorrect) {
        String message;
        if (isCorrect) {
            message = "Correct! Your final score is: " + score;
        } else {
            message = "Time's up! Your final score is: " + score;
        }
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
        ks2Window.getMainPage().incrementProgress();
    }
}
