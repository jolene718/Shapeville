import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * ScoreManager handles loading, saving, and updating the player's total score.
 * <p>
 * The score is persisted in a local file and can be retrieved or updated as
 * needed.
 * </p>
 */
public class ScoreManager {
    /** Default score file used by the application. */
    public static final String SCORE_FILE_NAME = "player_score.txt";
    private static final Path SCORE_FILE = Paths.get(SCORE_FILE_NAME);
    /** The player's total score */
    private int totalScore;

    /**
     * Constructs a ScoreManager and loads the score from file.
     */
    public ScoreManager() {
        loadScore();
    }

    /**
     * Loads the score from the file.
     * If the file does not exist or is invalid, the score is set to 0.
     */
    private void loadScore() {
        try (BufferedReader reader = Files.newBufferedReader(SCORE_FILE)) {
            String line = reader.readLine();
            if (line != null) {
                totalScore = Integer.parseInt(line.trim());
            }
        } catch (IOException | NumberFormatException e) {
            totalScore = 0;
        }
    }

    /**
     * Saves the current score to the file.
     */
    private void saveScore() {
        try (BufferedWriter writer = Files.newBufferedWriter(SCORE_FILE)) {
            writer.write(String.valueOf(totalScore));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the total score by adding the specified score and saves it.
     *
     * @param score the score to add
     */
    public void updateScore(int score) {
        totalScore += score;
        saveScore();
    }

    /**
     * Gets the player's total score.
     *
     * @return the total score
     */
    public int getTotalScore() {
        return totalScore;
    }

    /**
     * Overwrites the player's total score and persists it immediately.
     *
     * @param totalScore new total score value
     */
    public void setTotalScore(int totalScore) {
        this.totalScore = Math.max(0, totalScore);
        saveScore();
    }
}
