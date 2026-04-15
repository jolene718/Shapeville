import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * KS2GameWindow provides the UI for the KS2 mini-games selection in Shapeville.
 * <p>
 * Users can choose between Task 3 (Area Calculation) and Task 4 (Circle
 * Calculations).
 * The window also provides navigation back to the main homepage.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Task selection panel for Task 3 and Task 4</li>
 * <li>Custom colored buttons for each task</li>
 * <li>Home button to return to the main page</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * ShapevilleHomepage homepage = new ShapevilleHomepage();
 * new KS2GameWindow(homepage).setVisible(true);
 * </pre>
 */
public class KS2GameWindow extends JFrame {
    /** Reference to the main Shapeville homepage */
    private final ShapevilleHomepage mainPage;

    /**
     * Constructs a KS2GameWindow and initializes the UI.
     *
     * @param mainPage the main Shapeville homepage
     */
    public KS2GameWindow(ShapevilleHomepage mainPage) {
        this.mainPage = mainPage;
        setTitle("KS2 Mini-Games");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create task panel
        JPanel taskPanel = createTaskPanel();
        add(taskPanel, BorderLayout.CENTER);

        // Create bottom button panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Creates the panel containing task selection buttons.
     *
     * @return the task panel
     */
    private JPanel createTaskPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 10, 10));

        JButton task3Button = createTaskButton("Task 3 - Shape Areas", new Color(181, 230, 29));
        JButton task4Button = createTaskButton("Task 4 - Circle Calculations", new Color(255, 174, 201));

        panel.add(task3Button);
        panel.add(task4Button);

        return panel;
    }

    /**
     * Creates a task selection button with the specified text and background color.
     *
     * @param text            the button text
     * @param backgroundColor the button background color
     * @return the task button
     */
    private JButton createTaskButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setBackground(backgroundColor);
        button.setForeground(Color.BLACK);

        if (text.startsWith("Task 3")) {
            button.addActionListener(createTask3Listener());
        } else if (text.startsWith("Task 4")) {
            button.addActionListener(createTask4Listener());
        }

        return button;
    }

    /**
     * Creates the ActionListener for Task 3 button.
     *
     * @return the ActionListener for Task 3
     */
    private ActionListener createTask3Listener() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                KS2GameWindow.this.setVisible(false);
                new Task3Window(KS2GameWindow.this).setVisible(true);
            }
        };
    }

    /**
     * Creates the ActionListener for Task 4 button.
     *
     * @return the ActionListener for Task 4
     */
    private ActionListener createTask4Listener() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                KS2GameWindow.this.setVisible(false);
                new Task4Window(KS2GameWindow.this).setVisible(true);
            }
        };
    }

    /**
     * Creates the bottom button panel containing the Home button.
     *
     * @return the button panel
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(800, 60));

        JButton homeButton = createHomeButton();
        panel.add(homeButton);

        return panel;
    }

    /**
     * Creates the Home button, which returns to the main page.
     *
     * @return the Home button
     */
    private JButton createHomeButton() {
        JButton button = new JButton("Home");
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(220, 220, 220));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.addActionListener(createHomeButtonListener());

        return button;
    }

    /**
     * Creates the ActionListener for the Home button.
     *
     * @return the ActionListener for the Home button
     */
    private ActionListener createHomeButtonListener() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPage.setVisible(true);
                dispose();
            }
        };
    }

    /**
     * Returns the homepage that launched this window.
     *
     * @return homepage window
     */
    public ShapevilleHomepage getMainPage() {
        return mainPage;
    }
}
