package ca.bcit.comp2522.lab8;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads and stores a list of country names read from a file.
 *
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class WorldList
{
    private final List<String> listOfCountries;

    /**
     * Constructs a WorldList by reading country names from the given file path.
     *
     * @param directory the path to the file containing country names
     *
     * @throws IOException if the file cannot be read
     */
    public WorldList(final String directory) throws IOException
    {
        this.listOfCountries = readCountries(directory);
    }

    private final List<String> readCountries(final String directory) throws IOException
    {
        final Path path;
        final List<String> countries;

        path = Paths.get(directory);
        countries = new ArrayList<>();

        try (final BufferedReader reader = Files.newBufferedReader(path))
        {
            String line;

            while ((line = reader.readLine()) != null)
            {
                countries.add(line);
            }

            return countries;
        }

        catch (final IOException e)
        {
            throw new IOException("Failed to grab from: \")" + directory + "\"");
        }
    }

    /**
     * Returns the list of country names.
     *
     * @return the list of country names read from the file
     */
    public final List<String> getListOfCountries()
    {
        return this.listOfCountries;
    }
}