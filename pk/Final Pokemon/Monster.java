public class Monster extends Creature {
    public Monster(String collectionNumber, String name, int grade, PokeType pokemonType, int pokeEne, String zMove, int hp, int specialAttack, int defense, int specialDefense, int speed) {
        super(collectionNumber, name, grade, pokemonType, pokeEne, zMove, hp, specialAttack, defense, specialDefense, speed);
    }

    public Monster(Creature creature) {
        super(creature.getCollectionNumber(), creature.getName(), creature.getGrade(), creature.getPokemonType(), creature.getPokeEne(), creature.getzMove(), creature.getHp(), creature.getSpecialAttack(), creature.getDefense(), creature.getSpecialDefense(), creature.getSpeed());
    }
}