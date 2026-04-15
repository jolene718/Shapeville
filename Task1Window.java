import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/**
 * The Task1Window class provides the UI and logic for the "Shape
 * Identification" game in Shapeville.
 * <p>
 * Users are presented with random 2D or 3D shape images and must enter the
 * correct shape name.
 * The game supports switching between 2D and 3D tasks, tracks the user's score,
 * and provides feedback for each attempt.
 * After all shapes are completed, the score and progress are updated on the
 * main page.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Randomized shape selection without repetition for each session</li>
 * <li>Switching between 2D and 3D shape identification tasks</li>
 * <li>Score calculation based on number of attempts</li>
 * <li>Immediate feedback and automatic progression to the next shape</li>
 * <li>Integration with the main homepage and KS1 game window</li>
 * </ul>
 *
 * Usage:
 *
 * <pre>
 * ShapevilleHomepage homepage = new ShapevilleHomepage();
 * KS1GameWindow ks1Window = new KS1GameWindow(homepage);
 * new Task1Window(ks1Window, homepage).setVisible(true);
 * </pre>
 *
 * @author
 */
public class Task1Window extends JFrame {
    private final KS1GameWindow ks1Window;
    private final ShapevilleHomepage mainPage;
    private int score = 0;
    private int currentShapeIndex;
    private int attemptCount = 0;
    private boolean is2DTask = true; // Indicates whether the current task is 2D shapes
    private final Set<Integer> used2DShapeIndices = new HashSet<>(); // Used 2D shape indices
    private final Set<Integer> used3DShapeIndices = new HashSet<>(); // Used 3D shape indices
    private final Random random = new Random();
    private boolean sessionApplied;

    // 2D shape image paths
    private static final String[] SHAPE_2D_IMAGES = {
            "/resources/shapes/circle.png",
            "/resources/shapes/square.png",
            "/resources/shapes/triangle.png",
            "/resources/shapes/rectangle.png",
            "/resources/shapes/oval.png",
            "/resources/shapes/octagon.png",
            "/resources/shapes/heptagon.png",
            "/resources/shapes/rhombus.png",
            "/resources/shapes/pentagon.png",
            "/resources/shapes/hexagon.png",
            "/resources/shapes/kite.png"
    };

    // 2D shape names
    private static final String[] SHAPE_2D_NAMES = {
            "Circle", "Square", "Triangle", "Rectangle", "Oval", "Octagon", "Heptagon", "Rhombus", "Pentagon",
            "Hexagon", "Kite"
    };

    // 3D shape image paths
    private static final String[] SHAPE_3D_IMAGES = {
            "/resources/shapes/cube.png",
            "/resources/shapes/cuboid.png",
            "/resources/shapes/cylinder.png",
            "/resources/shapes/sphere.png",
            "/resources/shapes/triangular prism.png",
            "/resources/shapes/square-based pyramid.png",
            "/resources/shapes/cone.png",
            "/resources/shapes/tetrahedron.png"
    };

    // 3D shape names
    private static final String[] SHAPE_3D_NAMES = {
            "Cube", "Cuboid", "Cylinder", "Sphere", "Triangular Prism", "Square-based Pyramid", "Cone", "Tetrahedron"
    };

    private JLabel imageLabel;
    private JLabel scoreLabel;
    private JTextField answerField;
    private JLabel feedbackLabel;
    private JButton submitBtn;
    private JButton homeBtn;
    private JButton switchTaskButton;

    // Color constants (consistent with Extra1GameWindow)
    private static final Color BG_WHITE = Color.WHITE;
    private static final Color TEXT_BLACK = Color.BLACK;
    private static final Color SUCCESS_GREEN = new Color(0, 153, 0);
    private static final Color ERROR_RED = new Color(204, 0, 0);
    private static final Color BUTTON_GRAY = new Color(230, 230, 230);

    /**
     * Constructs a Task1Window for the shape identification game.
     *
     * @param ks1Window the parent KS1 game window
     * @param mainPage  the main Shapeville homepage
     */
    public Task1Window(KS1GameWindow ks1Window, ShapevilleHomepage mainPage) {
        this.ks1Window = ks1Window;
        this.mainPage = mainPage;
        initializeUI();
        loadRandomShape();
    }

    /**
     * Initializes the user interface components and layout.
     */
    private void initializeUI() {
        setTitle("Task 1: Shape Identification");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BG_WHITE);

        // Top panel (title, score, task switch button)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.setBackground(BG_WHITE);

        JLabel title = new JLabel("Shape Identification Game");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(title);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(scoreLabel);

        switchTaskButton = new JButton("Switch to 3D Task");
        switchTaskButton.setFont(new Font("Arial", Font.BOLD, 14));
        switchTaskButton.setBackground(BUTTON_GRAY);
        switchTaskButton.addActionListener(e -> switchTask());
        topPanel.add(switchTaskButton);

        add(topPanel, BorderLayout.NORTH);

        // Image display area
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Bottom panel (input area, feedback label, Home button)
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(BG_WHITE);

        // Input area
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(BG_WHITE);

        JLabel prompt = new JLabel("Enter Shape Name:");
        prompt.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(prompt);

        answerField = new JTextField(10);
        answerField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(answerField);

        submitBtn = new JButton("Submit");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        submitBtn.setBackground(BUTTON_GRAY);
        submitBtn.addActionListener(e -> checkAnswer());
        inputPanel.add(submitBtn);

        bottomPanel.add(inputPanel);

        // Feedback label
        feedbackLabel = new JLabel("", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setPreferredSize(new Dimension(800, 30));
        bottomPanel.add(feedbackLabel);

        // Home button
        homeBtn = new JButton("Home");
        homeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        homeBtn.setBackground(BUTTON_GRAY);
        homeBtn.addActionListener(e -> returnToHome());

        JPanel homeBtnPanel = new JPanel();
        homeBtnPanel.setBackground(BG_WHITE);
        homeBtnPanel.add(homeBtn);
        bottomPanel.add(homeBtnPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Switches between 2D and 3D shape identification tasks.
     * Resets score and used shape indices.
     */
    private void switchTask() {
        is2DTask = !is2DTask;
        used2DShapeIndices.clear();
        used3DShapeIndices.clear();
        attemptCount = 0;
        score = 0;
        scoreLabel.setText("Score: 0");

        // Update button text
        if (is2DTask) {
            switchTaskButton.setText("Switch to 3D Task");
        } else {
            switchTaskButton.setText("Switch to 2D Task");
        }

        // Load the first shape of the new task
        loadRandomShape();
    }

    /**
     * Loads a random shape image for the current task (2D or 3D).
     * Ensures no repetition within a session.
     * If all shapes are completed, updates score and progress, and shows result
     * dialog.
     */
    private void loadRandomShape() {
        attemptCount = 0;
        String[] shapeImages = is2DTask ? SHAPE_2D_IMAGES : SHAPE_3D_IMAGES;
        Set<Integer> usedIndices = is2DTask ? used2DShapeIndices : used3DShapeIndices;

        // Check if all shapes are completed
        if (usedIndices.size() == shapeImages.length) {
            mainPage.updateScore(score);
            mainPage.updateProgress(mainPage.getProgress() + 10);
            showResult("All shapes completed!\nFinal Score: " + score);
            return;
        }

        // Generate a non-repeating random index
        int index;
        do {
            index = random.nextInt(shapeImages.length);
        } while (usedIndices.contains(index));

        currentShapeIndex = index;
        usedIndices.add(index);
        String path = shapeImages[index];

        try {
            imageLabel.setText("");
            imageLabel.setIcon(ResourceUtils.loadScaledIcon(path, 300, 300));
        } catch (Exception e) {
            imageLabel.setIcon(null);
            imageLabel.setText("Unable to load image: " + path);
        }
    }

    /**
     * Checks the user's answer for the current shape.
     * Updates score and feedback, and automatically loads the next shape.
     */
    private void checkAnswer() {
        String answer = answerField.getText().trim();
        String[] shapeNames = is2DTask ? SHAPE_2D_NAMES : SHAPE_3D_NAMES;
        String correct = shapeNames[currentShapeIndex];
        attemptCount++;

        if (answer.equalsIgnoreCase(correct)) {
            // Calculate score (Basic/Advanced rules)
            int points = is2DTask
                    ? (attemptCount == 1 ? 3 : attemptCount == 2 ? 2 : 1)
                    : (attemptCount == 1 ? 6 : attemptCount == 2 ? 4 : 2);

            score += points;
            scoreLabel.setText("Score: " + score);

            // Show correct feedback
            String attemptText = attemptCount == 1 ? "First try!" : attemptCount == 2 ? "Second try!" : "Third try!";
            feedbackLabel.setText(" Correct! " + attemptText + " +" + points + " Points");
            feedbackLabel.setForeground(SUCCESS_GREEN);
            submitBtn.setEnabled(false);

            // Automatically load the next question after 1.5 seconds
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    SwingUtilities.invokeLater(() -> {
                        loadRandomShape();
                        answerField.setText("");
                        feedbackLabel.setText("");
                        submitBtn.setEnabled(true);
                    });
                }
            }, 1500);
        } else {
            if (attemptCount >= 3) {
                // After three wrong attempts, show the correct answer and load the next
                // question
                feedbackLabel.setText("Correct Answer: " + correct);
                feedbackLabel.setForeground(ERROR_RED);
                submitBtn.setEnabled(false);

                Timer timer = new Timer();
                timer.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        SwingUtilities.invokeLater(() -> {
                            loadRandomShape();
                            answerField.setText("");
                            feedbackLabel.setText("");
                            submitBtn.setEnabled(true);
                        });
                    }
                }, 3000);
            } else {
                // Show remaining attempts
                feedbackLabel.setText("Wrong! Remaining Attempts: " + (3 - attemptCount));
                feedbackLabel.setForeground(ERROR_RED);
            }
        }
    }

    /**
     * Returns to the main homepage, updating the score and progress.
     */
    private void returnToHome() {
        applySessionResults();
        ks1Window.setVisible(true);
        dispose();
    }

    /**
     * Shows a result dialog with the given message, then returns to the homepage.
     *
     * @param message the message to display in the dialog
     */
    private void showResult(String message) {
        JOptionPane.showMessageDialog(this, message, "Task Completed", JOptionPane.INFORMATION_MESSAGE);
        returnToHome();
    }

    private void applySessionResults() {
        if (sessionApplied) {
            return;
        }
        sessionApplied = true;
        if (score > 0) {
            mainPage.updateScore(score);
        }
        mainPage.incrementProgress();
    }

    /**
     * Gets the current score for this task session.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Main method for testing the Task1Window independently.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ShapevilleHomepage homepage = new ShapevilleHomepage();
            KS1GameWindow ks1Window = new KS1GameWindow(homepage);
            new Task1Window(ks1Window, homepage).setVisible(true);
        });
    }
}
