import java.util.*;

public class BattleScreen {
//    private Battle battle = new Battle();
    private List<Creature> creatures;
    private List<userPokemon> userPokemons;
    private List<Monster> cpuPokemons;
    private Leaderboard leaderboard;
    private String username;

    public BattleScreen(List<Creature> creatures, Leaderboard leaderboard) {
        this.creatures = creatures;
        this.userPokemons = new ArrayList<>();
        this.cpuPokemons = new ArrayList<>();
        this.leaderboard = leaderboard;

    }


    public void displayBattleScreen() {
        Scanner input = new Scanner(System.in);
        int option2;

        // Randomly generate a list of 4 creatures, each with a unique grade (1 to 4)
        List<Creature> selectedCreatures = generateRandomCreatures(creatures);
        // Sort the creatures by grade
        selectedCreatures.sort(new Comparator<Creature>() {
            @Override
            public int compare(Creature c1, Creature c2) {
                return Integer.compare(c1.getGrade(), c2.getGrade());
            }
        });

        for (int i = 0; i < selectedCreatures.size(); i++) {
            Creature creature = selectedCreatures.get(i);
            String level = "*".repeat(creature.getGrade()); // Assuming getGrade() returns the Pokémon grade
            System.out.println((i + 1) + ". " + level + " POKEMON - " + creature.getName() + " - PE: " + creature.getPokeEne());
        }

        System.out.println("CHOOSE WHICH POKEMON YOU WISH TO BATTLE");
        int option = input.nextInt();


        switch (option) {

            case 1:
                System.out.println("You've chosen one star difficulty");
                break;
            case 2:
                System.out.println("You've chosen two star difficulty");
                break;
            case 3:
                System.out.println("You've chosen three star difficulty");
                break;
            case 4:
                System.out.println("You've chosen four star difficulty");
                break;

            default:
                System.out.println("Invalid choice, Please enter between 1-4");
                System.exit(0);
        }

//      Initialising the first cpu pokemon
        Monster monster1 = new Monster(selectedCreatures.get(option-1));
        System.out.println("First monster is: " + monster1.getName());

        System.out.println();

        List<Creature> userCreatures = getRandomCreaturesForUser(creatures);
        for (Creature creature : userCreatures) {
            System.out.println(creature.getName() + " Grade: " + creature.getGrade());
        }
        while (true) {
            System.out.println("CHOOSE WHICH POKEMON YOU WANT TO PUT ON THE DISK [1, 2 OR 3]");

            try {
                option2 = input.nextInt(); // Read user input

                if (option2 < 1 || option2 > 3) {
                    System.out.println("Invalid choice. Please choose a number between 1 and 3.");
                } else {
                    break; // Exit the loop if the choice is valid
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please enter a number between 1 and 3.");
                input.next(); // Clear the invalid input
            }
        }

//      Initialising the first user pokemon

        userPokemon userPokemon1 = new userPokemon(userCreatures.get(option2 - 1));
        System.out.println("First user pokemon is: " + userPokemon1.getName());

//      Initialising the second cpu pokemon
        Monster monster2 = new Monster(roar(creatures));
        System.out.println("Second monster pokemon is: " + monster2.getName());

//      Need to choose between either rental pokemon or in pokemon deck
        Creature randomCreature = getRentalPokemon(creatures);
        System.out.println("Second user pokemon is: " + randomCreature.getName());
        userPokemon userPokemon2 = new userPokemon(randomCreature);

        userPokemons.add(userPokemon1);
        userPokemons.add(userPokemon2);
        cpuPokemons.add(monster1);
        cpuPokemons.add(monster2);


        Battle2 battle = new Battle2(userPokemons,cpuPokemons, leaderboard, username);
        battle.startBattle(username);

    }

    public static List<Creature> generateRandomCreatures(List<Creature> creatures) {
        Random random = new Random();
        List<Creature> selectedCreatures = new ArrayList<>();
        boolean[] gradesSelected = new boolean[5]; // Index 0 unused, grades 1-4

        while (selectedCreatures.size() < 4) {
            Creature creature = creatures.get(random.nextInt(creatures.size()));
            int grade = creature.getGrade();
            if (grade >= 1 && grade <= 4 && !gradesSelected[grade]) {
                selectedCreatures.add(creature);
                gradesSelected[grade] = true;
            }
        }

        return selectedCreatures;
    }


    private static List<Creature> getRandomCreaturesForUser(List<Creature> creatures) {
        Random random = new Random();
        List<Creature> selectedCreatures = new ArrayList<>();
        List<Integer> usedIndexes = new ArrayList<>();

        while (selectedCreatures.size() < 3) {
            int index = random.nextInt(creatures.size());
            if (!usedIndexes.contains(index)) {
                selectedCreatures.add(creatures.get(index));
                usedIndexes.add(index);
            }
        }

        return selectedCreatures;
    }

    private Creature roar(List<Creature> creatures){
        Scanner input = new Scanner(System.in);
        System.out.println("Press enter to continue");
        input.nextLine();

        Random random = new Random();
//        Minimum and maximum PokeEne
        int min=1220;
        int max=5040;
        int randomNumber = random.nextInt((max - min) + 1) + min;

        System.out.println("Random number between " + min + " and " + max + ": " + randomNumber);
        Creature closestCreature = findClosestPokeEne(creatures, randomNumber);

        if (closestCreature != null) {
            System.out.println("The creature with the closest pokeEne is: " + closestCreature.getName() + " with a PE of " + closestCreature.getPokeEne());
        } else {
            System.out.println("No creatures found.");
        }
        return closestCreature;
    }

    private static Creature findClosestPokeEne(List<Creature> creatures, int targetPokeEne) {
        Creature closestCreature = null;
        int minDifference = Integer.MAX_VALUE;

        for (Creature creature : creatures) {
            int currentDifference = Math.abs(creature.getPokeEne() - targetPokeEne);
            if (currentDifference < minDifference) {
                minDifference = currentDifference;
                closestCreature = creature;
            }
        }

        return closestCreature;
    }

    private Creature getRentalPokemon(List<Creature> creatures) {
        Random random = new Random();
        int index = random.nextInt(creatures.size());
        return creatures.get(index);
    }

}
