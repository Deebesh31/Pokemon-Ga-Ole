import java.io.*;
import java.util.HashMap;

public class LoginManager {
    private HashMap<String, String> users;
    private final String filePath = "accounts.csv";

    public LoginManager() {
        users = new HashMap<>();
        loadUsers();
    }

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 2) {
                    String username = values[0];
                    String password = values[1];
                    users.put(username, password);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("User data file not found. Starting with an empty user list.");
        } catch (IOException e) {
            System.out.println("Error loading user data.");
            e.printStackTrace();
        }
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String username : users.keySet()) {
                String password = users.get(username);
                bw.write(username + "," + password);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving user data.");
            e.printStackTrace();
        }
    }

    public boolean registerUser(String username, String password, String confirmPassword) {
        if (users.containsKey(username)) {
            System.out.println("Error: Username already exists. Please try again.");
            return false;
        }
        if (!password.equals(confirmPassword)) {
            System.out.println("Error: Passwords do not match. Please try again.");
            return false;
        }
        users.put(username, password);
        saveUsers();
        return true;
    }

    public boolean loginUser(String username, String password) {
        if (!users.containsKey(username) || !users.get(username).equals(password)) {
            System.out.println("Error: Invalid username or password. Please try again.");
            return false;
        }
        return true;
    }

    private void saveAccount(String username, String password) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(username + "," + password + ",0");  // Initial score is 0
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error writing to file: " + filePath);
            e.printStackTrace();
        }
    }
}

