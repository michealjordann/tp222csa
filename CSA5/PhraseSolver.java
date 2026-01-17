package CSA5;
import java.util.Scanner;

public class PhraseSolver
{
    /* your code here - attributes */
    private Player player1;
    private Player player2;
    private Board board;
    private boolean solved;

    /* your code here - constructor(s) */
    public PhraseSolver()
    {
        player1 = new Player();
        player2 = new Player();
        board = new Board();
        solved = false;
    }

    public void play()
    {
        Scanner scan = new Scanner(System.in);
        int turn = 1;
        solved = false;

        while (!solved)
        {
            Player currentplayer;
            if (turn == 1)
            {
                currentplayer = player1;
            }
            else
            {
                currentplayer = player2;
            }

            System.out.println(player1.getName() + " has " + player1.getPoints() + " points");
            System.out.println(player2.getName() + " has " + player2.getPoints() + " points");
            System.out.println("Turn: " + currentplayer.getName());
            System.out.println("Phrase: " + board.getSolvedPhrase());
            System.out.println("Letter value: " + board.getCurrentLetterValue());
            System.out.print("Your guess: ");

            String next = scan.nextLine().toUpperCase();

            if (next.length() == 1)
            {
                if (!Character.isLetter(next.charAt(0)))
                {
                    System.out.println("Please enter a valid letter");
                    continue;
                }
            }
            else
            {
                for (int i = 0; i < next.length(); i++)
                {
                    if (!Character.isLetter(next.charAt(i)) && next.charAt(i) != ' ')
                    {
                        System.out.println("Please enter a valid phrase");
                        next = "";
                        break;
                    }
                }
                if (next.equals("")) continue;
            }

            int times = 0;

            if (board.isSolved(next))
            {
                solved = true;
            }
            else if (next.length() == 1)
            {
                times = board.guessLetter(next);

                if (times > 0)
                {
                    currentplayer.addPoints(board.getCurrentLetterValue() * times);

                    if (board.isFullySolved())
                    {
                        solved = true;
                    }
                }
            }

            if (!solved && times == 0)
            {
                if (turn == 1)
                    turn = 2;
                else
                    turn = 1;

                board.setLetterValue();
                System.out.println("Wrong guess");
            }
            else
            {
                board.setLetterValue();
            }

            if (solved)
            {
                System.out.println(currentplayer.getName() + " solved it, they win");
                System.out.println("Answer: " + board.getPhrase());
                System.out.println("Scores:");
                System.out.println(player1.getName() + ": " + player1.getPoints());
                System.out.println(player2.getName() + ": " + player2.getPoints());
            }
        }
    }
}
