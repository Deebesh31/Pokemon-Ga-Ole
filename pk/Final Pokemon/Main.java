import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Game game = new Game();
            game.start();
        } catch (NumberFormatException e) {
            //error message if an error occurs within the format of the number
            System.out.println("Invalid number format. Please enter correct input values: " + e.getMessage());
        }
    }
}