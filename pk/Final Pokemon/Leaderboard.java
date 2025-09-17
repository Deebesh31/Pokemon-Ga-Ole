import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Leaderboard {
    private Map<String, Integer> userScores;
    private String filePath;


    public Leaderboard(String filePath) {
        userScores = new HashMap<>();
        this.filePath = filePath;
        loadUserScores();
    }

    private void loadUserScores() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                if (values.length == 3) {
                    String username = values[0].trim();
                    String password = values[1].trim(); // Handle password if needed
                    int score;

                    try {
                        score = Integer.parseInt(values[2].trim());
                        if (username.isEmpty() || password.isEmpty()) {
                            // Handle case where username or password is empty
                            System.err.println("Invalid data: username or password is empty.");
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing score for user " + username + ". Make sure the score is an integer.");
                        continue;
                    }

                    userScores.put(username, score);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + filePath);
            e.printStackTrace();
        }
    }


    public void updateUserScore(String username, int newScore) {
        Integer currentScore = userScores.get(username);
        if (currentScore == null) {
            userScores.put(username, newScore);
        } else {
            userScores.put(username, currentScore + newScore); // Cumulative score
        }
        saveUserScores();
    }


    private void saveUserScores() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Map.Entry<String, Integer> entry : userScores.entrySet()) {
                bw.write(entry.getKey() + ",password," + entry.getValue());  // Use a placeholder for password
                bw.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error writing to file: " + filePath);
            e.printStackTrace();
        }
    }

    public Map<String, Integer> getUserScores() {
        return userScores;
    }
}

