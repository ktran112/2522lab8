package ca.bcit.comp2522.lab8;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Records and writes game event logs to timestamped files.
 *
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class LoggerService
{
    private final String FILE_EXTENSION = ".txt";

    private final List<String> logs;

    /**
     * Constructs a LoggerService with an empty log list.
     */
    public LoggerService()
    {
        this.logs = new ArrayList<>();
    }

    /**
     * Writes all recorded logs to a timestamped file in the given directory.
     *
     * @param directory the path to the directory where the log file will be created
     * @param name the base name appended to the timestamp in the filename
     * @throws IOException if the file cannot be created or written to
     */
    public final void logGame(final String directory,
                              final String name) throws IOException
    {
        final DateTimeFormatter formatter;
        final Path path;
        final String logName;

        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

        logName = LocalDateTime.now().format(formatter) + name + this.FILE_EXTENSION;
        path = Paths.get(directory, logName);

        try (final BufferedWriter writer = Files.newBufferedWriter(path,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND))
        {
            writer.write(this.logs.size());

            for (final String line : this.logs)
            {
                writer.write(line);
                writer.newLine();
            }
        }

        catch (final IOException e)
        {
            throw new IOException("Failed to write to: \"" + path + "\"", e);
        }
    }

    /**
     * Logs a correct guess event with the number of attempts taken.
     *
     * @param guess the correct guess entered by the user
     * @param attempts the number of attempts taken to guess correctly
     */
    public final void logCorrect(final String guess,
                                 final int attempts)
    {
        final String timestamp;
        final StringBuilder result;

        timestamp = Instant.now().toString();

        result = new StringBuilder();

        result.append(timestamp)
                .append(" | ")
                .append(guess)
                .append(" | CORRECT IN ")
                .append(attempts)
                .append(" ATTEMPTS");

        this.logs.add(result.toString());
    }

    /**
     * Logs an incorrect guess event with the number of matching characters.
     *
     * @param guess the incorrect guess entered by the user
     * @param attempts the current attempt number
     * @param matches the number of characters in the correct position
     */
    public final void logIncorrect(final String guess,
                                   final int attempts,
                                   final int matches)
    {
        final String timestamp;
        final StringBuilder result;

        timestamp = Instant.now().toString();

        result = new StringBuilder();

        result.append(timestamp)
                .append(" | ")
                .append("Guess: ")
                .append(guess)
                .append("| Incorrect | Current attempt: ")
                .append(attempts)
                .append(" | Matches: ")
                .append(matches);

        this.logs.add(result.toString());
    }

    /**
     * Logs a guess that was rejected due to incorrect length.
     *
     * @param guess the guess entered by the user
     * @param attempts the current attempt number
     * @param expectedLength the required length of the answer
     * @param actualLength the length of the user's guess
     */
    public final void logIncorrectLength(final String guess,
                                         final int attempts,
                                         final int expectedLength,
                                         final int actualLength)
    {
        final String timestamp;
        final StringBuilder result;

        timestamp = Instant.now().toString();

        result = new StringBuilder();

        result.append(timestamp)
                .append(" | ")
                .append("Guess: ")
                .append(guess)
                .append(" | Incorrect Length: ")
                .append(actualLength)
                .append(" | Expected Length: ")
                .append(expectedLength)
                .append(" | Current attempt: ")
                .append(attempts);

        this.logs.add(result.toString());
    }
}