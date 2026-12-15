package forestfire;

import java.util.Random;

public class RandomDeciderImpl implements RandomDecider {

    private final Random random = new Random();

    @Override
    public boolean burnsSpontaneously(double pBurn) {
        return random.nextDouble() < pBurn;
    }

    @Override
    public boolean treeGrows(double pGrowth) {
        return random.nextDouble() < pGrowth;
    }
}
