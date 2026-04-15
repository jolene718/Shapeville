import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.Set;

/**
 * Task2Window provides the UI and logic for the angle identification challenge
 * in Shapeville.
 */
public class Task2Window extends JFrame {
    private static final String[] ANGLE_TYPES = { "acute", "right", "obtuse", "straight", "reflex" };
    private static final String[] ANGLE_IMAGES = {
            "/resources/angles/acute_angle.jpg",
            "/resources/angles/right_angle.jpg",
            "/resources/angles/obtuse_angle.jpg",
            "/resources/angles/straight_angle.jpg",
            "/resources/angles/reflex_angle.jpg"
    };

    private final KS1GameWindow ks1Window;
    private final ShapevilleHomepage mainPage;
    private final Set<String> identifiedAngles = new HashSet<>();

    private JLabel resultLabel;
    private JLabel angleTypeLabel;
    private JLabel angleImageLabel;
    private JTextField angleField;
    private JLabel scoreLabel;

    private int attempts = 0;
    private int score = 0;
    private int currentAngle;
    private String correctAngleType;
    private boolean sessionApplied;

    public Task2Window(KS1GameWindow ks1Window, ShapevilleHomepage mainPage) {
        this.ks1Window = ks1Window;
        this.mainPage = mainPage;

        setTitle("KS1 - Task 2: Identification of Angle Types");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        add(createTopPanel(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.WHITE);
        topPanel.setPreferredSize(new Dimension(900, 60));

        JLabel titleLabel = new JLabel("Angle Identification Challenge!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        topPanel.add(titleLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(Color.BLACK);
        topPanel.add(scoreLabel);

        return topPanel;
    }

    private JPanel createMainPanel() {
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputPanel.setBackground(Color.WHITE);

        JLabel instructionLabel = new JLabel("Enter an angle (10 to 350 degrees, in multiples of 10):");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(instructionLabel);

        angleField = new JTextField(10);
        angleField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(angleField);

        JButton submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(new Color(230, 230, 230));
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitAngle();
            }
        });
        inputPanel.add(submitButton);

        resultLabel = new JLabel();
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setForeground(Color.BLACK);

        angleTypeLabel = new JLabel();
        angleTypeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        angleTypeLabel.setForeground(Color.BLACK);

        angleImageLabel = new JLabel();
        angleImageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.add(inputPanel);
        mainPanel.add(resultLabel);
        mainPanel.add(angleTypeLabel);
        mainPanel.add(angleImageLabel);

        return mainPanel;
    }

    private JPanel createBottomPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        buttonPanel.add(createHomeButton());
        return buttonPanel;
    }

    private void submitAngle() {
        try {
            currentAngle = Integer.parseInt(angleField.getText().trim());
            if (currentAngle < 10 || currentAngle > 350 || currentAngle % 10 != 0) {
                resultLabel.setText("Please enter a valid angle (10 to 350 degrees, in multiples of 10).");
                resultLabel.setForeground(Color.RED);
                return;
            }

            correctAngleType = getAngleType(currentAngle);
            if (identifiedAngles.contains(correctAngleType)) {
                resultLabel.setText("You have already identified this type of angle.");
                resultLabel.setForeground(Color.RED);
                return;
            }

            displayAngleImage(correctAngleType);
            attempts = 0;
            promptForAngleType();
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number.");
            resultLabel.setForeground(Color.RED);
        }
    }

    private void promptForAngleType() {
        String userAnswer = JOptionPane.showInputDialog(this,
                "Identify the type of angle (acute, right, obtuse, straight, reflex):");
        checkAngleType(userAnswer);
    }

    private void checkAngleType(String userAnswer) {
        if (userAnswer == null) {
            return;
        }

        attempts++;
        if (userAnswer.equalsIgnoreCase(correctAngleType)) {
            int points = Math.max(1, 4 - attempts);
            score += points;
            scoreLabel.setText("Score: " + score);
            resultLabel.setText("Correct! Great job! (+" + points + " points)");
            resultLabel.setForeground(new Color(0, 153, 0));
            angleTypeLabel.setText("Correct Angle Type: " + correctAngleType);
            angleTypeLabel.setForeground(new Color(0, 153, 0));

            identifiedAngles.add(correctAngleType);
            if (identifiedAngles.size() == ANGLE_TYPES.length) {
                applySessionResults();
                JOptionPane.showMessageDialog(this,
                        "Congratulations! You have identified all types of angles.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                ks1Window.setVisible(true);
                dispose();
            }
        } else if (attempts >= 3) {
            resultLabel.setText("Wrong! The correct angle type is: " + correctAngleType);
            resultLabel.setForeground(Color.RED);
            angleTypeLabel.setText("Correct Angle Type: " + correctAngleType);
            angleTypeLabel.setForeground(Color.RED);
        } else {
            resultLabel.setText("Try again! You have " + (3 - attempts) + " attempts left.");
            resultLabel.setForeground(Color.RED);
            promptForAngleType();
        }
    }

    private String getAngleType(int angle) {
        if (angle < 90) {
            return "acute";
        }
        if (angle == 90) {
            return "right";
        }
        if (angle < 180) {
            return "obtuse";
        }
        if (angle == 180) {
            return "straight";
        }
        return "reflex";
    }

    private void displayAngleImage(String angleType) {
        int index = -1;
        for (int i = 0; i < ANGLE_TYPES.length; i++) {
            if (ANGLE_TYPES[i].equals(angleType)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            try {
                angleImageLabel.setText("");
                angleImageLabel.setIcon(ResourceUtils.loadScaledIcon(ANGLE_IMAGES[index], 320, 240));
            } catch (Exception e) {
                angleImageLabel.setIcon(null);
                angleImageLabel.setText("Unable to load image");
            }
        }
    }

    private JButton createHomeButton() {
        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(new Color(220, 220, 220));
        homeButton.setForeground(Color.BLACK);
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                applySessionResults();
                ks1Window.setVisible(true);
                dispose();
            }
        });
        return homeButton;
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

    public int getScore() {
        return score;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ShapevilleHomepage homepage = new ShapevilleHomepage();
            KS1GameWindow ks1Window = new KS1GameWindow(homepage);
            new Task2Window(ks1Window, homepage).setVisible(true);
        });
    }
}
