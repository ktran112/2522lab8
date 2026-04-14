package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Utility class for reading and writing the high score file.
 *
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class HighScoreService
{
    public static final String PREFIX_TEXT = "CURRENT=";
    private static final String HIGH_SCORE_FILE = "highscore.txt";

    private HighScoreService() {}

    /**
     * Reads the current high score from the high score file.
     *
     * @param directory the path to the directory containing the high score file
     *
     * @return the current high score as a string, or "No best" if no score has been recorded
     *
     * @throws IOException if the file cannot be read
     */
    public static final String readHighScore(final String directory) throws IOException
    {
        final Path path;
        final String content;

        path = Paths.get(directory + HIGH_SCORE_FILE);
        content = Files.readString(path);

        if (content.isBlank())
        {
            return "No best";
        }

        return content.substring(PREFIX_TEXT.length());
    }

    /**
     * Writes a new high score to the high score file.
     *
     * @param directory the path to the directory containing the high score file
     * @param newScore the new high score value to write
     *
     * @throws IOException if the file cannot be written to
     */
    public static final void writeHighScore(final String directory,
                                            final String newScore) throws IOException
    {
        final Path path;

        path = Paths.get(directory + HIGH_SCORE_FILE);

        Files.writeString(path, PREFIX_TEXT + newScore);
    }
}