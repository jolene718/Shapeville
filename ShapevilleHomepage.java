import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The main homepage window of Shapeville, responsible for displaying the main
 * menu, progress, and score.
 */
public class ShapevilleHomepage extends JFrame {
    private static final int WIDTH = 900;
    private static final int HEIGHT = 700;
    private static final int TASK_PROGRESS_INCREMENT = 10;

    private final ScoreManager scoreManager = new ScoreManager();
    private int currentScore = scoreManager.getTotalScore();
    private int progress = 0;

    private JProgressBar progressBar;
    private JLabel scoreLabel;

    /**
     * Constructor. Initializes the homepage window, sets window properties, and
     * adds all functional panels.
     */
    public ShapevilleHomepage() {
        setTitle("Shapeville - Geometry Learning Adventure");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Applies the standard progress increment used by the task windows.
     */
    public void incrementProgress() {
        updateProgress(progress + TASK_PROGRESS_INCREMENT);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(119, 181, 254));
        headerPanel.setPreferredSize(new Dimension(WIDTH, 100));

        JLabel titleLabel = new JLabel("Shapeville");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel);
        return headerPanel;
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("Welcome to Shapeville!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(welcomeLabel);

        mainPanel.add(Box.createVerticalStrut(20));

        JLabel levelLabel = new JLabel("Select your game level:");
        levelLabel.setFont(new Font("Arial", Font.BOLD, 18));
        levelLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(levelLabel);

        mainPanel.add(Box.createVerticalStrut(10));

        JPanel levelPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        levelPanel.setBackground(Color.WHITE);
        levelPanel.add(createLevelButton("KS1 - Basic Shapes", new Color(255, 192, 203), "KS1"));
        levelPanel.add(createLevelButton("KS2 - Area Calculation", new Color(173, 216, 230), "KS2"));
        levelPanel.add(createLevelButton("Extra Task 1", new Color(255, 218, 185), "EXTRA1"));
        levelPanel.add(createLevelButton("Extra Task 2", new Color(152, 251, 152), "EXTRA2"));
        mainPanel.add(levelPanel);

        mainPanel.add(Box.createVerticalStrut(30));

        JLabel progressTitle = new JLabel("Learning Progress:");
        progressTitle.setFont(new Font("Arial", Font.BOLD, 18));
        progressTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(progressTitle);

        mainPanel.add(Box.createVerticalStrut(10));

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(progress);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Arial", Font.PLAIN, 14));
        progressBar.setForeground(new Color(119, 181, 254));
        progressBar.setPreferredSize(new Dimension(WIDTH - 100, 30));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(progressBar);

        mainPanel.add(Box.createVerticalStrut(10));

        scoreLabel = new JLabel("Current Score: " + currentScore);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(scoreLabel);

        return mainPanel;
    }

    private JButton createLevelButton(String text, Color backgroundColor, String gameType) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(backgroundColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 80));
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ShapevilleHomepage.this.setVisible(false);
                switch (gameType) {
                    case "KS1":
                        new KS1GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "KS2":
                        new KS2GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "EXTRA1":
                        new Extra1GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "EXTRA2":
                        new Extra2GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    default:
                        ShapevilleHomepage.this.setVisible(true);
                        break;
                }
            }
        });
        return button;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setPreferredSize(new Dimension(WIDTH, 80));

        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(new Color(220, 220, 220));
        homeButton.setForeground(Color.BLACK);
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ShapevilleHomepage.this,
                        "You are already on the home page!",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton endSessionButton = new JButton("End session");
        endSessionButton.setFont(new Font("Arial", Font.BOLD, 16));
        endSessionButton.setBackground(new Color(255, 99, 71));
        endSessionButton.setForeground(Color.WHITE);
        endSessionButton.setFocusPainted(false);
        endSessionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ShapevilleHomepage.this,
                        "You earned " + currentScore + " points in this session. Goodbye!",
                        "Session End",
                        JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
        });

        buttonPanel.add(homeButton);
        buttonPanel.add(Box.createHorizontalStrut(50));
        buttonPanel.add(endSessionButton);

        return buttonPanel;
    }

    /**
     * Updates the current score and refreshes the score display label.
     *
     * @param newScore the score to add
     */
    public void updateScore(int newScore) {
        currentScore += newScore;
        scoreManager.setTotalScore(currentScore);
        scoreLabel.setText("Current Score: " + currentScore);
    }

    /**
     * Updates the learning progress and refreshes the progress bar display.
     *
     * @param newProgress the new progress value
     */
    public void updateProgress(int newProgress) {
        progress = Math.max(0, Math.min(100, newProgress));
        progressBar.setValue(progress);
    }

    /**
     * Gets the current learning progress.
     *
     * @return current progress percentage
     */
    public int getProgress() {
        return progress;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShapevilleHomepage::new);
    }
}