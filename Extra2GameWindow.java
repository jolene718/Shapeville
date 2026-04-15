import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Extra2GameWindow provides the UI and logic for the composite shape area bonus
 * game in Shapeville.
 */
public class Extra2GameWindow extends JFrame {
    private static final int MAX_IMAGE_WIDTH = 700;
    private static final int FIRST_ATTEMPT_SCORE = 6;
    private static final int SECOND_ATTEMPT_SCORE = 4;
    private static final int THIRD_ATTEMPT_SCORE = 2;

    private static final Color BG_WHITE = Color.WHITE;
    private static final Color TEXT_BLACK = Color.BLACK;
    private static final Color TIMER_WARNING = Color.RED;
    private static final Color SUCCESS_GREEN = new Color(0, 153, 0);
    private static final Color ERROR_RED = new Color(204, 0, 0);
    private static final Color BUTTON_GRAY = new Color(230, 230, 230);

    private final ShapevilleHomepage mainPage;
    private final JTextField answerField;
    private final JLabel feedbackLabel;
    private final JButton submitBtn;
    private final JPanel drawingPanel;
    private final JLabel scoreLabel;
    private final JLabel timerLabel;

    private final double[] correctAreas = { 50.24, 367.38, 377.85, 464.37, 10.68, 150.72, 351.68, 490.625 };
    private final String[] questionImages = { "q_1", "q_2", "q_3", "q_4", "q_5", "q_6", "q_7", "q_8" };
    private final String[] solutionImages = { "a_1", "a_2", "a_3", "a_4", "a_5", "a_6", "a_7", "a_8" };

    private int shapeIndex = 0;
    private double correctAnswer = 0;
    private int attempt = 0;
    private int score = 0;
    private Timer timer;
    private int timeLeft = 300;
    private boolean showSolution = false;
    private boolean sessionApplied;

    public Extra2GameWindow(ShapevilleHomepage mainPage) {
        this.mainPage = mainPage;
        setTitle("Bonus 2: Sector of a Circle Area");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BG_WHITE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.setBackground(BG_WHITE);

        JLabel title = new JLabel("Sector of a Circle Area");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(title);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(scoreLabel);

        timerLabel = new JLabel("Time: 5:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(timerLabel);
        add(topPanel, BorderLayout.NORTH);

        drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(BG_WHITE);

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(BG_WHITE);
        JLabel prompt = new JLabel("Enter Area:");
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

        feedbackLabel = new JLabel("", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setPreferredSize(new Dimension(800, 30));
        bottomPanel.add(feedbackLabel);

        JButton homeBtn = new JButton("Home");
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
        generateQuestion();
        startTimer();
    }

    private void generateQuestion() {
        if (shapeIndex >= correctAreas.length) {
            showResult("All shapes completed!\nFinal Score: " + score);
            return;
        }

        correctAnswer = correctAreas[shapeIndex];
        answerField.setText("");
        attempt = 0;
        showSolution = false;
        feedbackLabel.setText("");
        drawingPanel.repaint();
    }

    private void checkAnswer() {
        try {
            double userAnswer = Double.parseDouble(answerField.getText().trim());
            if (Math.abs(userAnswer - correctAnswer) < 0.5) {
                int points = calculatePoints();
                score += points;
                scoreLabel.setText("Score: " + score);
                feedbackLabel.setText("Correct! " + getAttemptText() + " +" + points + " Points");
                feedbackLabel.setForeground(SUCCESS_GREEN);
                submitBtn.setEnabled(false);

                Timer delay = new Timer();
                delay.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        SwingUtilities.invokeLater(() -> {
                            shapeIndex++;
                            generateQuestion();
                            submitBtn.setEnabled(true);
                        });
                    }
                }, 1500);
            } else {
                attempt++;
                if (attempt >= 3) {
                    feedbackLabel.setText("Correct Answer: " + correctAnswer);
                    feedbackLabel.setForeground(ERROR_RED);
                    showSolution = true;
                    drawingPanel.repaint();
                    submitBtn.setEnabled(false);

                    Timer delay = new Timer();
                    delay.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            SwingUtilities.invokeLater(() -> {
                                shapeIndex++;
                                generateQuestion();
                                submitBtn.setEnabled(true);
                            });
                        }
                    }, 3000);
                } else {
                    feedbackLabel.setText("Wrong! Remaining Attempts: " + (3 - attempt));
                    feedbackLabel.setForeground(ERROR_RED);
                }
            }
        } catch (NumberFormatException ex) {
            feedbackLabel.setText("Please enter a valid number.");
            feedbackLabel.setForeground(ERROR_RED);
        }
    }

    private int calculatePoints() {
        return switch (attempt) {
            case 0 -> FIRST_ATTEMPT_SCORE;
            case 1 -> SECOND_ATTEMPT_SCORE;
            case 2 -> THIRD_ATTEMPT_SCORE;
            default -> 0;
        };
    }

    private String getAttemptText() {
        return switch (attempt) {
            case 0 -> "First try!";
            case 1 -> "Second try!";
            case 2 -> "Third try!";
            default -> "";
        };
    }

    private void returnToHome() {
        applySessionResults();
        if (timer != null) {
            timer.cancel();
        }
        mainPage.setVisible(true);
        dispose();
    }

    private void startTimer() {
        timeLeft = 300;
        if (timer != null) {
            timer.cancel();
        }

        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (timeLeft > 0) {
                        timeLeft--;
                        int minutes = timeLeft / 60;
                        int seconds = timeLeft % 60;
                        timerLabel.setText("Time: " + minutes + ":" + (seconds < 10 ? "0" : "") + seconds);
                        timerLabel.setForeground(timeLeft <= 30 ? TIMER_WARNING : TEXT_BLACK);
                    } else {
                        timer.cancel();
                        showResult("Time's up!\nFinal Score: " + score);
                    }
                });
            }
        }, 0, 1000);
    }

    private void showResult(String message) {
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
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

    class DrawingPanel extends JPanel {
        private final ImageIcon[] questionIcons;
        private final ImageIcon[] solutionIcons;

        DrawingPanel() {
            questionIcons = new ImageIcon[questionImages.length];
            solutionIcons = new ImageIcon[solutionImages.length];
            for (int i = 0; i < questionImages.length; i++) {
                questionIcons[i] = loadImage("/images/" + questionImages[i] + ".jpg");
                solutionIcons[i] = loadImage("/images/" + solutionImages[i] + ".jpg");
            }
        }

        private ImageIcon loadImage(String path) {
            try {
                return ResourceUtils.loadScaledIcon(path, MAX_IMAGE_WIDTH, 420);
            } catch (Exception e) {
                System.err.println("Failed to load image: " + path);
                return new ImageIcon();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (shapeIndex >= questionImages.length) {
                return;
            }

            ImageIcon icon = showSolution ? solutionIcons[shapeIndex] : questionIcons[shapeIndex];
            if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
                g.setColor(ERROR_RED);
                g.setFont(new Font("Arial", Font.BOLD, 16));
                g.drawString("Image Load Error", 20, 40);
                return;
            }

            Image img = icon.getImage();
            int imgWidth = img.getWidth(this);
            int imgHeight = img.getHeight(this);

            if (imgWidth > MAX_IMAGE_WIDTH) {
                double scaleFactor = (double) MAX_IMAGE_WIDTH / imgWidth;
                imgWidth = MAX_IMAGE_WIDTH;
                imgHeight = (int) (imgHeight * scaleFactor);

                BufferedImage resizedImg = new BufferedImage(imgWidth, imgHeight, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2d = resizedImg.createGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.drawImage(img, 0, 0, imgWidth, imgHeight, this);
                g2d.dispose();
                img = resizedImg;
            }

            int x = (getWidth() - imgWidth) / 2;
            int y = (getHeight() - imgHeight) / 2;
            g.drawImage(img, x, y, this);

            g.setFont(new Font("Arial", Font.BOLD, 16));
            if (!showSolution) {
                g.setColor(TEXT_BLACK);
                g.drawString("Shape #" + (shapeIndex + 1), 20, 40);
                g.drawString("Area = ?", 20, 60);
            } else {
                g.setColor(SUCCESS_GREEN);
                g.drawString("Solution for Shape #" + (shapeIndex + 1), 20, 40);
            }
        }
    }
}