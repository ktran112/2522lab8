package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.util.*;

public class Game
{
    private static final int MIN_INPUT_LEN = 0;
    private static final int MAX_INPUT_LEN = 50;
    private static final int MIN_MISMATCH = 1;
    private static final int START_COUNT = 0;
    private static final String EXIT_COMMAND = "QUIT";
    private static final String GAME_THEME_SINGULAR = "country";
    private static final String GAME_THEME_PLURAL = "countries";

    private final List<String> list;

    public Game(final List<String> list) throws IOException
    {
        this.list = list;
    }

    private static final boolean validateInput(final String input)
    {
        return !(input == null || input.isBlank());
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
            System.out.printf("Input was invalid (%s). Try again.\n", input);
            System.out.println("Your guess: ");
            input = scan.nextLine().trim().toLowerCase();
        }

        return input;
    }

    private final String checkAnswer(final String answer,
                                     final String input)
    {
        if (input.equalsIgnoreCase("quit"))
        {
            System.out.println("Bye!");
            return "quit";
        }

        final char[] answerArray;
        final char[] inputArray;
        int mismatchCount;
        int currentAttempts;

        answerArray = answer.toLowerCase().toCharArray();
        inputArray = input.toLowerCase().toCharArray();
        mismatchCount = START_COUNT;
        currentAttempts = START_COUNT;


        if (inputArray.length != answerArray.length)
        {
            System.out.printf("Wrong length (%d). Need %d\n", inputArray.length, answerArray.length);
            return "incorrect";
        }

        if (Arrays.equals(answerArray,inputArray))
        {
            System.out.printf("Correct in %d attempts! %s was: %s.\n\n", currentAttempts, capitalizeFirstLetter(GAME_THEME_SINGULAR), answer);
            return "win";
        }

        else
        {
            for (int i = 0; i < answerArray.length; ++i)
            {
                if (answerArray[i] == inputArray[i])
                {
                    ++mismatchCount;
                }
            }

            System.out.println("Not it. " +
                                mismatchCount +
                                ((mismatchCount == MIN_MISMATCH) ? " letters " : " letter ") +
                                "correct (right position)");
        }

        return "incorrect";
  }

  public final void startGame() throws IOException
  {
      final Game game;
      final String answer;
      boolean quit;
      String result;

      game = new Game(list);
      answer = game.chooseRandom();
      quit = false;

      while (!quit)
      {
          System.out.printf("LUCKY VAULT — %s MODE. Type QUIT to exit.\n", GAME_THEME_SINGULAR.toUpperCase());
          System.out.printf("Secret word length: %d\n", answer.length());

          // TODO Logic for high score needs to be here

          result = game.checkAnswer(answer, game.userInput());

          while (true)
          {
              if (result.equals("quit"))
              {
                  quit = true;
                  break;
              }

              else if (result.equals("win"))
              {
                  //Add win to score file
                  break;
              }

              else
              {
                  result = game.checkAnswer(answer, game.userInput());
              }
          }
      }
  }

    private static String capitalizeFirstLetter(final String str)
    {
      return str.substring(0,1).toUpperCase() + str.substring(1).toLowerCase();
    }

}
