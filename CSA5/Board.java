package CSA5;
import java.io.File;
import java.util.Scanner;

public class Board
{
    private String solvedPhrase;
    private String phrase;
    private int currentLetterValue;

    public Board()
    {
        phrase = loadPhrase();
        solvedPhrase = "";

        for (int i = 0; i < phrase.length(); i++)
        {
            if (phrase.substring(i, i + 1).equals(" "))
                solvedPhrase += "  ";
            else
                solvedPhrase += "_ ";
        }

        setLetterValue();
    }

    public String getSolvedPhrase()
    {
        return solvedPhrase;
    }

    public String getPhrase()
    {
        return phrase;
    }

    public int getCurrentLetterValue()
    {
        return currentLetterValue;
    }

    public void setLetterValue()
    {
        int randomInt = ((int)(Math.random() * 10) + 1) * 100;
        currentLetterValue = randomInt;
    }

    public boolean isSolved(String guess)
    {
        return phrase.equals(guess);
    }

    public boolean isFullySolved()
    {
        return !solvedPhrase.contains("_");
    }

    private String loadPhrase()
    {
        String tempPhrase = "";
        int numOfLines = 0;

        try
        {
            Scanner sc = new Scanner(new File("phrases.txt"));
            while (sc.hasNextLine())
            {
                tempPhrase = sc.nextLine().trim();
                numOfLines++;
            }
        }
        catch(Exception e)
        {
            System.out.println("Error reading phrases.txt");
        }

        int randomInt = (int)(Math.random() * numOfLines) + 1;

        try
        {
            int count = 0;
            Scanner sc = new Scanner(new File("phrases.txt"));
            while (sc.hasNextLine())
            {
                count++;
                String temp = sc.nextLine().trim();
                if (count == randomInt)
                    tempPhrase = temp.toUpperCase();
            }
        }
        catch(Exception e)
        {
            System.out.println("Error reading phrases.txt");
        }

        return tempPhrase;
    }

    public int guessLetter(String guess)
    {
        int foundLetter = 0;
        String newSolvedPhrase = "";

        for (int i = 0; i < phrase.length(); i++)
        {
            String ch = phrase.substring(i, i + 1);
            if (ch.equals(guess))
            {
                newSolvedPhrase += guess + " ";
                foundLetter++;
            }
            else
            {
                newSolvedPhrase += solvedPhrase.substring(i * 2, i * 2 + 1) + " ";
            }
        }

        solvedPhrase = newSolvedPhrase;
        return foundLetter;
    }
}
