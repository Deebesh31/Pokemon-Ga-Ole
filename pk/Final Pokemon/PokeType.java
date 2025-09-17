
public class PokeType {

    //made public so that its accessible and static to belong to the class rather than specific instance
    //final means it cannot be changed once initialized
    //all the pokemon types listed below
    public static final PokeType BUG = new PokeType("BUG");
    public static final PokeType DARK = new PokeType("DARK");
    public static final PokeType DRAGON = new PokeType("DRAGON");
    public static final PokeType ELECTRIC = new PokeType("ELECTRIC");
    public static final PokeType FAIRY = new PokeType("FAIRY");
    public static final PokeType FIGHT = new PokeType("FIGHT");
    public static final PokeType FIRE = new PokeType("FIRE");
    public static final PokeType FLYING = new PokeType("FLYING");
    public static final PokeType GHOST = new PokeType("GHOST");
    public static final PokeType GRASS = new PokeType("GRASS");
    public static final PokeType GROUND = new PokeType("GROUND");
    public static final PokeType ICE = new PokeType("ICE");
    public static final PokeType NORMAL = new PokeType("NORMAL");
    public static final PokeType POISON = new PokeType("POISON");
    public static final PokeType PSYCHIC = new PokeType("PSYCHIC");
    public static final PokeType ROCK = new PokeType("ROCK");
    public static final PokeType STEEL = new PokeType("STEEL");
    public static final PokeType WATER = new PokeType("WATER");

    private String Typename;

    PokeType(String name) {
        this.Typename=name;
    }

    public String getName() {
        return Typename;
    }

    public static final double SUPEREFFECTIVE = 2.0;
    public static final double NORMALEFFECTIVE =1.0;
    public static final double NOEFFECTIVE = 0.0;
    public static final double NOTVERYEFFECTIVE = 0.5;

    // this is in percentage eg: super effective would mean x2 of the base dmg
    //2.0 means super effective
    //0.5 means not very effective
    //0 means almost no effect
    //1.0 means normal effect (default attack mark according to the chart)
    public double getEffectiveness(PokeType moveType) {
        if (this.Typename.equals(NORMAL.Typename)) {
            if (moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(STEEL.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(GHOST.Typename)) {
                return NOEFFECTIVE; // no effect
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(FIRE.Typename)) {
            if (moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(ICE.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(WATER.Typename) || moveType.Typename.equals(DRAGON.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(WATER.Typename)) {
            if (moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(FIRE.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(WATER.Typename) || moveType.Typename.equals(DRAGON.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(GRASS.Typename)) {
            if (moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(WATER.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(DRAGON.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(ELECTRIC.Typename)) {
            if (moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(WATER.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(ELECTRIC.Typename) || moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(DRAGON.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(GROUND.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(ICE.Typename)) {
            if (moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(DRAGON.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(ICE.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(WATER.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(FIGHT.Typename)) {
            if (moveType.Typename.equals(NORMAL.Typename) || moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(ICE.Typename) || moveType.Typename.equals(DARK.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(PSYCHIC.Typename) || moveType.Typename.equals(FAIRY.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(GHOST.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(POISON.Typename)) {
            if (moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(FAIRY.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(GHOST.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(STEEL.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(GROUND.Typename)) {
            if (moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(ELECTRIC.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(GRASS.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(FLYING.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(FLYING.Typename)) {
            if (moveType.Typename.equals(FIGHT.Typename) || moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(GRASS.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(ELECTRIC.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(PSYCHIC.Typename)) {
            if (moveType.Typename.equals(FIGHT.Typename) || moveType.Typename.equals(POISON.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(PSYCHIC.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(DARK.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(BUG.Typename)) {
            if (moveType.Typename.equals(GRASS.Typename) || moveType.Typename.equals(PSYCHIC.Typename) || moveType.Typename.equals(DARK.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(FIGHT.Typename) || moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(GHOST.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(FAIRY.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(ROCK.Typename)) {
            if (moveType.Typename.equals(FLYING.Typename) || moveType.Typename.equals(BUG.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(ICE.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(FIGHT.Typename) || moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(STEEL.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(GHOST.Typename)) {
            if (moveType.Typename.equals(GHOST.Typename) || moveType.Typename.equals(PSYCHIC.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(BUG.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(NORMAL.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(DRAGON.Typename)) {
            if (moveType.Typename.equals(DRAGON.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(STEEL.Typename)) {
                return NOTVERYEFFECTIVE;
            } else if (moveType.Typename.equals(FAIRY.Typename)) {
                return NOEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }

        } else if (this.Typename.equals(DARK.Typename)) {
            if (moveType.Typename.equals(GHOST.Typename) || moveType.Typename.equals(PSYCHIC.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(POISON.Typename) || moveType.Typename.equals(DARK.Typename) || moveType.Typename.equals(FAIRY.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(STEEL.Typename)) {
            if (moveType.Typename.equals(ROCK.Typename) || moveType.Typename.equals(ICE.Typename) || moveType.Typename.equals(FAIRY.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename) || moveType.Typename.equals(WATER.Typename) || moveType.Typename.equals(ELECTRIC.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else if (this.Typename.equals(FAIRY.Typename)) {
            if (moveType.Typename.equals(FIGHT.Typename) || moveType.Typename.equals(DRAGON.Typename) || moveType.Typename.equals(DARK.Typename)) {
                return SUPEREFFECTIVE;
            } else if (moveType.Typename.equals(GROUND.Typename) || moveType.Typename.equals(STEEL.Typename) || moveType.Typename.equals(FIRE.Typename)) {
                return NOTVERYEFFECTIVE;
            } else {
                return NORMALEFFECTIVE;
            }
        } else {
            return NORMALEFFECTIVE;
        }
    }




    @Override
    public String toString() {
        return Typename;
    }
}
