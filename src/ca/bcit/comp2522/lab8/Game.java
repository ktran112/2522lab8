package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.util.*;

/**
 * Manages the game loop, user input, and answer checking for the word game.
 *
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class Game
{
    private static final int MIN_INPUT_LEN = 0;
    private static final int MAX_INPUT_LEN = 50;
    private static final int MIN_MATCH = 1;
    private static final int START_COUNT = 1;
    private static final int MATCH_COUNT = 0;
    private static final String EXIT_COMMAND = "QUIT";
    private static final String INCORRECT_COMMAND = "INCORRECT";
    private static final String WIN_COMMAND = "WIN";
    private static final String GAME_THEME_SINGULAR = "country";
    private static final String GAME_THEME_PLURAL = "countries";
    private static final String HIGH_SCORE_DIRECTORY = "data/";
    private static final String LOGGER_DIRECTORY = "data/logs/";

    private final List<String> list;
    private final LoggerService logger;

    /**
     * Constructs a Game with the given list of possible answers.
     *
     * @param list the list of words used as possible answers
     *
     * @throws IOException if the logger service cannot be initialized
     */
    public Game(final List<String> list) throws IOException
    {
        this.list = list;
        this.logger = new LoggerService();
    }

    /*
     * Validates user input.
     * Constraints:
     *  - Cannot be null
     *  - Cannot be blank
     *  - Cannot be shorter than MIN_INPUT_LEN
     *  - Cannot be longer than MAX_INPUT_LEN
     *
     * @param input to be validated
     */
    private static final boolean validateInput(final String input)
    {
        return !(input == null ||
                input.isBlank() ||
                input.length() < MIN_INPUT_LEN ||
                input.length() > MAX_INPUT_LEN);
    }

    private final String chooseRandom()
    {
        final Random rng;

        rng = new Random();

        return this.list.get(rng.nextInt(this.list.size()));
    }

    private final String userInput()
    {
        String input;
        final Scanner scan;

        scan = new Scanner(System.in);

        System.out.println("Your guess: ");

        input = scan.nextLine().trim().toLowerCase();

        while (!validateInput(input))
        {
            System.out.println("Empty guess. Try again.");
            System.out.println("Your guess: ");
            input = scan.nextLine().trim().toLowerCase();
        }

        return input;
    }

    private final String checkAnswer(final String answer,
                                     final String input,
                                     final int currentAttempts) throws IOException
    {
        if (input.equalsIgnoreCase(EXIT_COMMAND))
        {
            System.out.println("Bye!");
            return EXIT_COMMAND;
        }

        final char[] answerArray;
        final char[] inputArray;
        int matchCount;

        answerArray = answer.toLowerCase().toCharArray();
        inputArray = input.toLowerCase().toCharArray();
        matchCount = MATCH_COUNT;

        if (inputArray.length != answerArray.length)
        {
            System.out.printf("Wrong length (%d). Need %d\n", inputArray.length, answerArray.length);

            this.logger.logIncorrectLength(input, currentAttempts, answerArray.length, inputArray.length);

            return INCORRECT_COMMAND;
        }

        if (Arrays.equals(answerArray, inputArray))
        {
            System.out.printf("Correct in %d attempts! %s was: %s.\n\n",
                    currentAttempts,
                    capitalizeFirstLetter(GAME_THEME_SINGULAR),
                    answer);

            final String oldScore;

            oldScore = HighScoreService.readHighScore(HIGH_SCORE_DIRECTORY);

            if (oldScore.equals("No best") || currentAttempts < Integer.parseInt(oldScore))
            {
                System.out.printf("NEW BEST for %s mode!\n\n", GAME_THEME_SINGULAR.toUpperCase());
                HighScoreService.writeHighScore(HIGH_SCORE_DIRECTORY, "" + currentAttempts);
            }

            this.logger.logCorrect(input, currentAttempts);

            return WIN_COMMAND;
        }

        else
        {
            for (int i = 0; i < answerArray.length; ++i)
            {
                if (answerArray[i] == inputArray[i])
                {
                    ++matchCount;
                }
            }

            System.out.println("Not it. " +
                    matchCount +
                    ((matchCount == MIN_MATCH) ? " letters " : " letter ") +
                    "correct (right position)");
        }

        this.logger.logIncorrect(input, currentAttempts, matchCount);

        return INCORRECT_COMMAND;
    }

    /**
     * Starts the main game loop, prompting the user for guesses until they quit or win.
     *
     * @throws IOException if logging or high score services cannot read or write files
     */
    public final void startGame() throws IOException
    {
        String answer;
        boolean quit;
        String result;
        int currentAttempts;

        quit = false;
        currentAttempts = START_COUNT;

        while (!quit)
        {
            answer = this.chooseRandom();
            System.out.printf("LUCKY VAULT — %s MODE. Type QUIT to exit.\n", GAME_THEME_SINGULAR.toUpperCase());
            System.out.printf("Secret word length: %d\n", answer.length());
            System.out.println("Current best: " + HighScoreService.readHighScore(HIGH_SCORE_DIRECTORY));

            result = this.checkAnswer(answer, this.userInput(), currentAttempts);

            while (true)
            {
                if (result.equals(EXIT_COMMAND))
                {
                    quit = true;
                    this.logger.logGame(LOGGER_DIRECTORY, GAME_THEME_SINGULAR);
                    break;
                }

                else if (result.equals(WIN_COMMAND))
                {
                    currentAttempts = START_COUNT;
                    break;
                }

                else
                {
                    ++currentAttempts;
                    result = this.checkAnswer(answer, this.userInput(), currentAttempts);
                }
            }
        }
    }

    private static final String capitalizeFirstLetter(final String str)
    {
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}