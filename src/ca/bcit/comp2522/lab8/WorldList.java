package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class WorldList
{
    private final List<String> listOfCountries;

    public WorldList(final String directory) throws IOException
    {
        listOfCountries = readCountries(directory);
    }

    private final List<String> readCountries(final String directory) throws IOException
    {
        Path path = Paths.get(directory);

        return Files.readAllLines(path);
    }

    public final List<String> getListOfCountries()
    {
        return listOfCountries;
    }
}
