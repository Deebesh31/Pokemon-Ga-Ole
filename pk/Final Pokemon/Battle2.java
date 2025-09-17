import java.util.*;

public class Battle2 {
    private final String currentUsername;
    private Random random = new Random();
    Scanner input = new Scanner(System.in);

    private List<userPokemon> userPokemons;
    private List<Monster> cpuPokemons;
    private Leaderboard leaderboard;
    private int totalUserDamageDealt = 0;
    private int totalUserDamageReceived = 0;

    private boolean isUserPokemon1Turn = true; // Track which user Pokémon is attacking
    private boolean isCpuPokemon1Turn = true; // Track which user Pokémon is attacking

    public Battle2(List<userPokemon> userPokemons, List<Monster> cpuPokemons, Leaderboard leaderboard, String currentUsername) {
        this.userPokemons = userPokemons;
        this.cpuPokemons = cpuPokemons;
        this.leaderboard = leaderboard;
        this.currentUsername = currentUsername;
    }

    public void startBattle(String username) {
        Scanner input = new Scanner(System.in);
        int existingScore;

        System.out.println("The Battle Has Started!");
        userPokemonStatus(userPokemons);
        cpuPokemonStatus(cpuPokemons);

        System.out.println();
        // Roll die to determine who attacks first

        boolean userTurn = rollDieToStart();
        System.out.println(userTurn ? "User starts the battle!" : "CPU starts the battle!");

        while (!isBattleOver()) {
            if (userTurn) {
                System.out.println("User's turn!");
                userTurn();
                System.out.println();
                System.out.println("Press enter to continue");
                input.nextLine();
            } else {
                System.out.println("CPU's turn!");
                cpuTurn();
                System.out.println();
                System.out.println("Press enter to continue");
                input.nextLine();
            }
            userTurn = !userTurn;
        }


        System.out.println(getBattleResult());

        System.out.println();

        existingScore = catchPokemons();

        int score = calculateScore(existingScore);
        System.out.println("Current score is: " + score);
        score += existingScore;
        System.out.println(Game.name + "'s Final Score: " + score);

        leaderboard.updateUserScore(Game.name, score);

        input.nextLine();


    }

    public boolean rollDieToStart() {
        return random.nextInt(2) == 0; // 50% chance to return true or false
    }


    public void userPokemonStatus(List<userPokemon> userPokemons) {
        for (int i = 0; i < userPokemons.size(); i++) {
            userPokemon p = userPokemons.get(i);
            System.out.println("User Pokemon" + (i + 1) + ": " + p.getName() + " with an HP of: " + p.getHp());
        }
    }

    public void cpuPokemonStatus(List<Monster> cpuPokemons) {
        for (int i = 0; i < cpuPokemons.size(); i++) {
            Monster p = cpuPokemons.get(i);
            System.out.println("Enemy Pokemon" + (i + 1) + ": " + p.getName() + " with an HP of: " + p.getHp());
        }
    }

    // Check if all Pokémon in the list have fainted
    public boolean areAllPokemonFainted(List<? extends Creature> pokemons) {
        for (Creature pokemon : pokemons) {
            if (pokemon.getHp() > 0) {
                return false;
            }
        }
        return true;
    }

    // Check if the battle is over
    public boolean isBattleOver() {
        return areAllPokemonFainted(userPokemons) || areAllPokemonFainted(cpuPokemons);
    }

    public String getBattleResult() {
        boolean allUserPokemonsFainted = areAllPokemonFainted(userPokemons);
        boolean allCpuPokemonsFainted = areAllPokemonFainted(cpuPokemons);

        if (allUserPokemonsFainted) {
            return "Enemy Wins"; // User team has lost
        } else if (allCpuPokemonsFainted) {
            return "User Wins"; // CPU team has lost
        } else {
            return "Battle Ongoing"; // Battle is still ongoing
        }
    }


    public void userTurn() {
        List<Integer> values = new ArrayList<>(Arrays.asList(5, 15, 20, 10, 35));
        Collections.shuffle(values);

        // Prompt the user to enter a number between 1 and 5
        Scanner scanner = new Scanner(System.in);
        int userChoice = 0;

        while (true) {
            System.out.println("Choose a number between 1 and 5:");

            try {
                userChoice = scanner.nextInt();

                // Validate the user input
                if (userChoice < 1 || userChoice > 5) {
                    System.out.println("Invalid choice. Please select a number between 1 and 5.");
                    continue; // Prompt User again
                }
                break; //Exit loop if input is valid
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number between 1 and 5.");
                scanner.next(); //Clear the invalid input
            }
        }

        // Select the value from the shuffled list based on user input
        int multiplier = values.get(userChoice - 1);
        System.out.println("You have selected the value: " + multiplier);


        // Choose the first Pokémon of the attacking team to perform the attack
        userPokemon attacker = isUserPokemon1Turn ? userPokemons.get(0) : userPokemons.get(1);

        // Check if the attacker is alive
        if (attacker.getHp() <= 0) {
            // Switch to the other Pokémon if the current one is fainted
            attacker = isUserPokemon1Turn ? userPokemons.get(1) : userPokemons.get(0);
            if (attacker.getHp() <= 0) {
                System.out.println("All user Pokémon have fainted. Attack Failed.");
                return;
            }
        }

        Monster defender1 = cpuPokemons.get(0);
        Monster defender2 = cpuPokemons.get(1);

        System.out.println(attacker.getName() + " is attacking with move " + attacker.getzMove());

        // Assume basic attack for now
        int damageToFirst = calculateDamageCPU(attacker, defender1, attacker.getPokemonType().getEffectiveness(defender1.getPokemonType()), multiplier);
        int damageToSecond = calculateDamageCPU(attacker, defender2, attacker.getPokemonType().getEffectiveness(defender2.getPokemonType()), multiplier);


        defender1.setHp(defender1.getHp() - damageToFirst);
        defender2.setHp(defender2.getHp() - damageToSecond);

        totalUserDamageDealt += damageToFirst + damageToSecond;

        cpuPokemonStatus(cpuPokemons);

        // Toggle attacker for next turn
        isUserPokemon1Turn = !isUserPokemon1Turn;
    }

    public void cpuTurn() {
        double multiplier = 0;
        // Initialize and shuffle the ArrayList
        ArrayList<String> actions = new ArrayList<>();
        actions.add("void");
        actions.add("void");
        actions.add("shield");
        actions.add("running");
        Collections.shuffle(actions);

        // Prompt the user to choose between 1 and 4
        Scanner scanner = new Scanner(System.in);
        int userChoice = 0;

        while (true) {
            System.out.println("Choose an option (1 to 4):");

            try {
                userChoice = scanner.nextInt();
                if (userChoice < 1 || userChoice > 4) {
                    System.out.println("Invalid choice. Please choose a number between 1 and 4.");
                    continue; // Prompt User Again
                }
                break; //Exit loop if invalid input is entered
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please choose a number between 1 and 4.");
                scanner.next(); //clear the invalid input
            }
        }

        // Get the selected action
        String selectedAction = actions.get(userChoice - 1);

        if (selectedAction == "void") {
            multiplier = 1;
        } else if (selectedAction == "shield") {
            multiplier = 0.2;
        } else if (selectedAction == "running") {
            multiplier = 0.05;
        }


        System.out.println("YOU GOT MULTIPLIER: " + multiplier);


        Monster attacker = isCpuPokemon1Turn ? cpuPokemons.get(0) : cpuPokemons.get(1);

        // Check if the attacker is alive
        if (attacker.getHp() <= 0) {
            // Switch to the other Pokémon if the current one is fainted
            attacker = isCpuPokemon1Turn ? cpuPokemons.get(1) : cpuPokemons.get(0);
            if (attacker.getHp() <= 0) {
                System.out.println("All CPU Pokémon have fainted. Cannot attack.");
                return;
            }
        }

        userPokemon defender1 = userPokemons.get(0);
        userPokemon defender2 = userPokemons.get(1);

        System.out.println(attacker.getName() + " is attacking with move " + attacker.getzMove());

        int damageToFirst = calculateDamageUser(attacker, defender1, attacker.getPokemonType().getEffectiveness(defender1.getPokemonType()), multiplier);
        int damageToSecond = calculateDamageUser(attacker, defender2, attacker.getPokemonType().getEffectiveness(defender2.getPokemonType()), multiplier);


        defender1.setHp(defender1.getHp() - damageToFirst);
        defender2.setHp(defender2.getHp() - damageToSecond);

        totalUserDamageReceived += damageToFirst + damageToSecond;

        userPokemonStatus(userPokemons);

        // Toggle attacker for next turn
        isCpuPokemon1Turn = !isCpuPokemon1Turn;
    }


    public int calculateDamageCPU(userPokemon attacker, Monster defender, double movePower, double multiplier) {
        int specialAttack = attacker.getSpecialAttack();
        int damage = (int) (0.05 * multiplier * specialAttack * movePower - ((defender.getSpecialDefense() - defender.getDefense()) * 0.1));
        return Math.min(damage, defender.getHp()); // Damage can't exceed the defender's current HP
    }

    public int calculateDamageUser(Monster attacker, userPokemon defender, double movePower, double multiplier) {
        int specialAttack = attacker.getSpecialAttack();
        int damage = (int) (0.15 * multiplier * specialAttack * movePower - ((defender.getSpecialDefense() - defender.getDefense()) * 0.1));
        return Math.min(damage, defender.getHp()); // Damage can't exceed the defender's current HP
    }

    private int calculateScore(int score) {
        score += totalUserDamageDealt - totalUserDamageReceived;
        if (Objects.equals(getBattleResult(), "User Wins")) {
            score += random.nextInt(21) + 20; // Random number between 20 and 40
        } else {
            score += random.nextInt(15) + 1; // Random number between 1 and 15
        }
        return Math.max(score, 0); // Ensure the score is not negative
    }

    //    Catching pokemon using pokeballs
    public int catchPokemons() {
        int tempScore = 0;
        List<PokeBall> pokeBalls = new ArrayList<>();
        pokeBalls.add(new PokeBall(PokeBall.Type.POKE_BALL));
        pokeBalls.add(new PokeBall(PokeBall.Type.GREAT_BALL));
        pokeBalls.add(new PokeBall(PokeBall.Type.ULTRA_BALL));
        pokeBalls.add(new PokeBall(PokeBall.Type.MASTER_BALL));

        Collections.shuffle(pokeBalls);


        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("Choose a number between 1 and 4:");

            try {
                choice = scanner.nextInt();

                //validate the user input
                if (choice < 1 || choice > 4) {
                    System.out.println("Invalid choice. Please select a number between 0 and 3.");
                    continue; //prompt user again
                }
                break; //exit the loop if input is valid
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please select a number between 0 and 3.");
                scanner.next(); //clear the invalid input
            }

        }

        PokeBall chosenBall = pokeBalls.get(choice - 1);

        System.out.println("You got: " + chosenBall);

        Monster monster1 = cpuPokemons.get(0);
        Monster monster2 = cpuPokemons.get(1);

        boolean isCaughtMonster1 = chosenBall.tryToCatch(monster1);
        boolean isCaughtMonster2 = chosenBall.tryToCatch(monster2);

        System.out.println("Trying to catch " + monster1.getName() + " with " + chosenBall.toString() + ": " + (isCaughtMonster1 ? "Caught!" : "Failed"));
        System.out.println("Trying to catch " + monster2.getName() + " with " + chosenBall.toString() + ": " + (isCaughtMonster2 ? "Caught!" : "Failed"));


        if (!isCaughtMonster1 && !isCaughtMonster2) {
            tempScore += random.nextInt(10) + 20;
            System.out.println("You got 2 bags of golden sand. Additional score is: " + tempScore);
        } else if ((!isCaughtMonster1 && isCaughtMonster2) || (isCaughtMonster1 && !isCaughtMonster2)) {
            tempScore += random.nextInt(10) + 10;
            System.out.println("You got only 1 bag of golden sand. Additional score is: " + tempScore);
        }
        return tempScore;
    }
}

