import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class GameAnalytics {
    public static final String DEFAULT_FILE = "gameAnalytics.txt";

    private int attempts;
    private int successful;
    private int questionsPerRound;
    private String filePath;

    public GameAnalytics() throws FileNotFoundException {
        this(DEFAULT_FILE);
    }

    public GameAnalytics(String path) throws FileNotFoundException {
        File game = new File(path);
        filePath = path;
        attempts = 0;
        successful = 0;
        questionsPerRound = 0;

        if (!game.isFile()) {
            save(filePath);
            return;
        }

        try (Scanner s = new Scanner(game)) {
            if (s.hasNextLine()) s.nextLine();
            attempts = readCount(s, attempts);
            if (s.hasNextLine()) s.nextLine();
            successful = readCount(s, successful);
            if (s.hasNextLine()) s.nextLine();
            questionsPerRound = readCount(s, questionsPerRound);
        }
    }

    private int readCount(Scanner s, int defaultValue) {
        if (!s.hasNextLine()) return defaultValue;
        try {
            return Integer.parseInt(s.nextLine().trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public void recordAttempt(boolean won, int questionsInRound) {
        attempts++;
        if (won) successful++;
        if (questionsInRound > 0) questionsPerRound += questionsInRound;
        save();
    }

    public void recordAttempt() {
        attempts++;
        save();
    }

    public void recordRound(boolean won, int questionsInRound) {
        recordAttempt(won, questionsInRound);
    }

    public void recordSuccessfulGuess() {
        successful++;
        save();
    }

    public void recordQuestion() {
        questionsPerRound++;
        save();
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSuccessful() {
        return successful;
    }

    public int getSuccessfulGuesses() {
        return successful;
    }

    public int getUnsuccessful() {
        return attempts - successful;
    }

    public int getQuestionsPerRound() {
        return questionsPerRound;
    }

    public int getTotalQuestions() {
        return questionsPerRound;
    }

    public double getAverageQuestionsPerRound() {
        return attempts == 0 ? 0.0 : (double) questionsPerRound / attempts;
    }

    public double getSuccessRate() {
        return attempts == 0 ? 0.0 : (double) successful * 100.0 / attempts;
    }

    public void save() {
        save(filePath);
    }

    public void save(String path) { // Used Github AI to help with this method
        try (PrintStream out = new PrintStream(path)) {
            out.println("Attempts:");
            out.println(attempts);
            out.println("Successful Games:");
            out.println(successful);
            out.println("Questions Per Round:");
            out.println(questionsPerRound);
        } catch (FileNotFoundException ex) {
            System.out.println("Warning: could not save analytics to " + path);
        }
    }

    public void printSummary() {
        printSummary(System.out);
    }

    public void printSummary(PrintStream out) {
        out.println("\nGame Analytics Across Sessions:");
        out.println("Total rounds: " + attempts);
        out.println("Successful guesses: " + successful);
        out.println("Unsuccessful guesses: " + getUnsuccessful());
        out.printf("Average questions per round: %.2f%n", getAverageQuestionsPerRound());
    }
}
