package forestfire;

public class Cell {

    private static double PBURN = 0.00006;
    private static double PGROWTH = 0.01;

    private State state = State.EMPTY;
    private RandomDecider randomDecider = new RandomDeciderImpl();

    public Cell() {
    }

    void setRandomDecider(RandomDecider randomDecider) {
        this.randomDecider = randomDecider;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasBurningNeighbour) {
        switch (state) {
            case BURNING:
                state = State.EMPTY;
                break;
            case TREE:
                if (hasBurningNeighbour || randomDecider.burnsSpontaneously(PBURN)) {
                    state = State.BURNING;
                }
                break;
            case EMPTY:
                if (randomDecider.treeGrows(PGROWTH)) {
                    state = State.TREE;
                }
                break;
        }
    }
}
