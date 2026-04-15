import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * KS1GameWindow provides the UI for the KS1 mini-games selection in Shapeville.
 * <p>
 * Users can choose between Task 1 and Task 2. The window also provides
 * navigation back to the main homepage.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Task selection panel for Task 1 and Task 2</li>
 * <li>Custom colored buttons for each task</li>
 * <li>Home button to return to the main page</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * ShapevilleHomepage homepage = new ShapevilleHomepage();
 * new KS1GameWindow(homepage).setVisible(true);
 * </pre>
 */
public class KS1GameWindow extends JFrame {
    /** Reference to the main Shapeville homepage */
    private final ShapevilleHomepage mainPage;

    /**
     * Constructs a KS1GameWindow and initializes the UI.
     *
     * @param mainPage the main Shapeville homepage
     */
    public KS1GameWindow(ShapevilleHomepage mainPage) {
        this.mainPage = mainPage;
        setTitle("KS1 Mini-Games");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set layout manager to BorderLayout
        setLayout(new BorderLayout());

        // Create a panel to hold the two Task buttons
        JPanel taskPanel = new JPanel();
        taskPanel.setLayout(new GridLayout(2, 1, 10, 10));

        // Add Task1 and Task2 selection buttons to the panel
        JButton task1Button = new JButton("Task 1 - Shape Identification");
        JButton task2Button = new JButton("Task 2 - Angle Identification");

        task1Button.setFont(new Font("Arial", Font.BOLD, 22));
        task1Button.setBackground(new Color(237, 222, 139));
        task1Button.setForeground(Color.BLACK);
        task2Button.setFont(new Font("Arial", Font.BOLD, 22));
        task2Button.setBackground(new Color(96, 143, 159));
        task2Button.setForeground(Color.BLACK);

        taskPanel.add(task1Button);
        taskPanel.add(task2Button);

        // Add ActionListener for Task1 button
        task1Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                KS1GameWindow.this.setVisible(false);
                new Task1Window(KS1GameWindow.this, mainPage).setVisible(true);
            }
        });

        // Add ActionListener for Task2 button
        task2Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                KS1GameWindow.this.setVisible(false);
                new Task2Window(KS1GameWindow.this, mainPage).setVisible(true);
            }
        });

        // Add the task panel to the center of the window
        add(taskPanel, BorderLayout.CENTER);

        // Create a panel for the Home button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setPreferredSize(new Dimension(800, 60));

        // Add the Home button to the panel
        JButton homeButton = createHomeButton();
        buttonPanel.add(homeButton);

        // Add the button panel to the bottom of the window
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Creates the Home button, which returns to the main page.
     *
     * @return the Home button
     */
    private JButton createHomeButton() {
        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(new Color(220, 220, 220));
        homeButton.setForeground(Color.BLACK);
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPage.setVisible(true);
                dispose();
            }
        });

        return homeButton;
    }
}
