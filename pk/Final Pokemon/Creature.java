public class Creature {
    private String collectionNumber;
    private String name;
    private int grade;
    private PokeType type;
    private int pokeEne;
    private String zMove;
    private int hp;
    private int specialAttack;
    private int defense;
    private int specialDefense;
    private int speed;

    public Creature(String cn, String n, int g, PokeType pt, int pe, String zm, int hp, int sa, int d, int sd, int s) {
        this.collectionNumber = cn;
        this.name = n;
        this.grade = g;
        this.type = pt;
        this.pokeEne = pe;
        this.zMove = zm;
        this.hp = hp;
        this.specialAttack = sa;
        this.defense = d;
        this.specialDefense = sd;
        this.speed = s;
    }

    public String getCollectionNumber() {
        return collectionNumber;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public PokeType getPokemonType(){
        return type;
    }

    public int getPokeEne() {
        return pokeEne;
    }

    public String getzMove() {
        return zMove;
    }

    public int getHp() {
        return hp;
    }

    public int getSpecialAttack() {
        return specialAttack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpecialDefense() {
        return specialDefense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void takeDamage(int damage){
        this.hp -= damage;
        if (hp<=0){
            hp =0;
            System.out.println("Pokemon fainted");
        }
    }



    @Override
    public String toString() {
        return "Creature{" +
                "collectionNumber='" + collectionNumber + '\'' +
                ", name='" + name + '\'' +
                ", grade=" + grade +
                ", pokemonType='" + type + '\'' +
                ", pokeEne=" + pokeEne +
                ", zMove='" + zMove + '\'' +
                ", hp=" + hp +
                ", specialAttack=" + specialAttack +
                ", defense=" + defense +
                ", specialDefense=" + specialDefense +
                ", speed=" + speed +
                '}';
    }



}
