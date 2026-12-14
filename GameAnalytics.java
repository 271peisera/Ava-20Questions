import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class GameAnalytics {
    private int attempts;
    private int successful;
    private int questionsPerRound;

    public GameAnalytics() throws FileNotFoundException{
        File game = new File("gameAnalytics.txt");
        Scanner s = new Scanner(game);

        s.nextLine();
        attempts = Integer.parseInt(s.nextLine());

        s.nextLine();
        successful = Integer.parseInt(s.nextLine());

        s.nextLine();
        questionsPerRound = Integer.parseInt(s.nextLine());

    }

}
