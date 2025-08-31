package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/
import java.io.*;
import java.util.*;

public class HighScores {
    private static final String FILE_NAME = "highscores.txt";

    // Save a new score with a name
    public static void saveScore(String name, int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(name + ":" + score);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Return high score
    public static int getHighScore() {
        int highScore = 0;
        File file = new File(FILE_NAME);

        if (!file.exists()) return 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    if (line.contains(":")) {
                        String[] parts = line.split(":");
                        int score = Integer.parseInt(parts[1].trim());
                        if (score > highScore) highScore = score;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid lines
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return highScore;
    }

    // Return a sorted list of top scores 
    public static List<String> getTopScores(int count) {
        List<String> entries = new ArrayList<>();

        File file = new File(FILE_NAME);
        if (!file.exists()) return entries;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(":")) {
                    String[] parts = line.split(":");
                    if (parts.length == 2) {
                        try {
                            int score = Integer.parseInt(parts[1].trim());
                            entries.add(parts[0] + ":" + score);
                        } catch (NumberFormatException e) {
                            // Skip invalid score
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Sort descending by score
        entries.sort((a, b) -> {
            int scoreA = Integer.parseInt(a.split(":")[1]);
            int scoreB = Integer.parseInt(b.split(":")[1]);
            return Integer.compare(scoreB, scoreA);
        });

        return entries.subList(0, Math.min(count, entries.size()));
    }
}