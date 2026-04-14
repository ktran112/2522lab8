package ca.bcit.comp2522.lab8;


import java.io.IOException;

public class Main
{
    public static void main(final String[] args) throws IOException
    {
        final WorldList countries;
        final Game game;

        countries = new WorldList("data/countries.txt");
        game = new Game(countries.getListOfCountries());

        game.startGame();
    }

}
