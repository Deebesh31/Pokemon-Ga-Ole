import java.util.List;
import java.util.Scanner;
import java.util.Map;

public class MainMenu {
    private Scanner scanner;
    private BattleScreen battleScreen;
    private List<Creature> creatures;
    private Leaderboard leaderboard;

    // Constructor
    public MainMenu(List<Creature> creatures, Leaderboard leaderboard) {
        this.creatures = creatures;
        this.battleScreen = new BattleScreen(creatures, leaderboard);
        this.leaderboard = leaderboard;
    }

    // Method to display the menu and handle user input
    public void displayMenu() {
        scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("WELCOME TO POKEMON GA-OLE. CHOOSE YOUR OPTION TO START");
            System.out.println("1. Battle and Catch Mode");
            System.out.println("2. Display Leaderboard");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println(
                            "  ____        _   _   _                        _    _____      _       _       __  __           _      \n" +
                                    " |  _ \\      | | | | | |                      | |  / ____|    | |     | |     |  \\/  |         | |     \n" +
                                    " | |_) | __ _| |_| |_| | ___    __ _ _ __   __| | | |     __ _| |_ ___| |__   | \\  / | ___   __| | ___ \n" +
                                    " |  _ < / _` | __| __| |/ _ \\  / _` | '_ \\ / _` | | |    / _` | __/ __| '_ \\  | |\\/| |/ _ \\ / _` |/ _ \\ \n" +
                                    " | |_) | (_| | |_| |_| |  __/ | (_| | | | | (_| | | |___| (_| | || (__| | | | | |  | | (_) | (_| |  __/ \n" +
                                    " |____/ \\__,_|\\__|\\__|_|\\___|  \\__,_|_| |_|\\__,_|  \\_____/\\__,_|\\__\\___|_| |_| |_|  |_|\\___/ \\__,_|\\___| \n"
                    );

                    System.out.println("Entering Battle and Catch Mode...");
                    battleScreen.displayBattleScreen();
                    break;
                case 2:
                    System.out.println(
                            "  _                           _                 _                                  _ \n" +
                                    " | |                         | |               | |                                | |\n" +
                                    " | |        ___    __ _    __| |   ___   _ __  | |__     ___     __ _   _ __    __| |\n" +
                                    " | |       / _ \\  / _` |  / _` |  / _ \\ | '__| | '_ \\   / _ \\   / _` | | '__|  / _` |\n" +
                                    " | |____  |  __/ | (_| | | (_| | |  __/ | |    | |_) | | (_) | | (_| | | |    | (_| |\n" +
                                    " |______|  \\___|  \\__,_|  \\__,_|  \\___| |_|    |_.__/   \\___/   \\__,_| |_|     \\__,_|\n"
                    );
                    displayLeaderboard();
                    break;
                case 3:
                    System.out.println(
                            "  ______          _   _     _                             \n" +
                                    " |  ____|        (_) | |   (_)                            \n" +
                                    " | |__    __  __  _  | |_   _   _ __     __ _             \n" +
                                    " |  __|   \\ \\/ / | | | __| | | | '_ \\   / _` |            \n" +
                                    " | |____   >  <  | | | |_  | | | | | | | (_| |  _   _   _ \n" +
                                    " |______| /_/\\_\\ |_|  \\__| |_| |_| |_|  \\__, | (_) (_) (_)\n" +
                                    "                                         __/ |            \n" +
                                    "                                        |___/             \n"
                    );
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3.");
                    break;
            }
        } while (choice != 3);

        scanner.close();
    }

    private void displayLeaderboard() {
        Map<String, Integer> userScores = leaderboard.getUserScores();

        List<Map.Entry<String, Integer>> sortedEntries = userScores.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .toList();

        String leftAlignFormat = "| %-15s | %-10s |%n";

        System.out.format("+-----------------+------------+%n");
        System.out.format("| Username        | Score      |%n");
        System.out.format("+-----------------+------------+%n");

        for (Map.Entry<String, Integer> entry : sortedEntries) {
            System.out.format(leftAlignFormat, entry.getKey(), entry.getValue());
        }

        System.out.format("+-----------------+------------+%n");
    }
}

