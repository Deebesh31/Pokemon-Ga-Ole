import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    //    private User user = new User(username, password);
    private static List<Creature> creatures;
    private Leaderboard leaderboard;
    static String name;
    LoginManager loginManager = new LoginManager();


    public Game(){
        creatures = new ArrayList<>();
        leaderboard = new Leaderboard("C:\\Users\\User\\Desktop\\pk\\pk\\Final Pokemon\\accounts.csv");
    }

    public void start() {
        loadCreatures("C:\\Users\\User\\Desktop\\pk\\pk\\Final Pokemon\\creatures_data.csv");
        name = loginOrRegister();
        MainMenu menu = new MainMenu(creatures, leaderboard);
        menu.displayMenu();
    }

    public void loadCreatures(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                String collectionNumber = values[0];
                String name = values[1];
                int grade = Integer.parseInt(values[2]);

                PokeType type = new PokeType(values[3]);

                int pokeEne = Integer.parseInt(values[4]);
                String zMove = values[5];
                int hp = Integer.parseInt(values[6]);
                int specialAttack = Integer.parseInt(values[7]);
                int defense = Integer.parseInt(values[8]);
                int specialDefense = Integer.parseInt(values[9]);
                int speed = Integer.parseInt(values[10]);

                Creature creature = new Creature(
                        collectionNumber, name, grade, type, pokeEne, zMove,
                        hp, specialAttack, defense, specialDefense, speed
                );

                creatures.add(creature);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void displayCreatures() {
        for (Creature creature : creatures) {
            System.out.println(creature.toString());
        }
    }

    public String loginOrRegister(){
        Scanner scanner = new Scanner(System.in);

        try {
            boolean loggedIn = false;
            String currentUsername = null;
            while (!loggedIn) {
                System.out.println("\n1. Login to existing account");
                System.out.println("2. Registration for new users");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        System.out.print("Enter username: ");
                        String loginUsername = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String loginPassword = scanner.nextLine();
                        if (loginManager.loginUser(loginUsername, loginPassword)) {
                            System.out.println("\nWelcome, " + loginUsername + "!");
                            currentUsername = loginUsername;
                            loggedIn = true;
                            break;
                        } else {
                            System.out.println("Invalid username or password.");
                            continue;
                        }


                    case "2":
                        System.out.print("Enter username: ");
                        String regUsername = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String regPassword = scanner.nextLine();
                        System.out.print("Confirm password: ");
                        String confirmPassword = scanner.nextLine();
                        if (loginManager.registerUser(regUsername, regPassword, confirmPassword)) {
                            currentUsername = regUsername;
                            System.out.println("\nRegistration successful.");
                        } else {
                            System.out.println("\nRegistration failed. Username may already exist.");
                            continue;
                        }
                        break;

                    case "3":
                        System.out.println("Exiting the system. Goodbye!");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice. Please try again.");
                        continue;
                }
                return currentUsername;
            }
        } catch (Exception e) {
            System.out.println("An error occurred. Please try again.");
            e.printStackTrace();

        }
        return "";
    }

}
