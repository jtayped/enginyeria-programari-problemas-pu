package apocalypse;

import java.util.Random;

public class RandomDeciderImpl implements RandomDecider {

    private final Random random = new Random();

    @Override
    public boolean getsInfected(double pInfect) {
        return random.nextDouble() < pInfect;
    }
}
