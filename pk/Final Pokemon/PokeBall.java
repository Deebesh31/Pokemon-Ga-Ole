import java.util.Random;

public class PokeBall {
    public enum Type {
        POKE_BALL(0.3),
        GREAT_BALL(0.5),
        ULTRA_BALL(0.8),
        MASTER_BALL(1.0); // Master Ball always catches

        private final double successRate;

        Type(double successRate) {
            this.successRate = successRate;
        }

        public double getSuccessRate() {
            return successRate;
        }
    }

    private Type type;
    private static Random random = new Random();

    public PokeBall(Type type) {
        this.type = type;
    }

    public boolean tryToCatch(Monster pokemon) {
        if (type == Type.MASTER_BALL) {
            return true; // Master Ball always catches
        }

        double randomValue = random.nextDouble(); // generates a value between 0.0 and 1.0
        return randomValue <= type.getSuccessRate();
    }

    @Override
    public String toString() {
        return type.toString();
    }
}
