package apocalypse;

public class Cell {

    private static double PINFECT = 0.00006;
    private static int RECOVERP = 5;

    private State state = State.SUSCEPTIBLE;
    private int daysInfected = 0;
    private RandomDecider randomDecider = new RandomDeciderImpl();

    public Cell() {
    }

    void setRandomDecider(RandomDecider randomDecider) {
        this.randomDecider = randomDecider;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasInfectedNeighbour) {
        switch (state) {
            case SUSCEPTIBLE:
                if (hasInfectedNeighbour || randomDecider.getsInfected(PINFECT)) {
                    state = State.INFECTED;
                    daysInfected = 0;
                }
                break;
            case INFECTED:
                // cada pas és un dia; als RECOVERP dies es recupera
                daysInfected++;
                if (daysInfected == RECOVERP) {
                    state = State.RECOVERED;
                }
                break;
            case RECOVERED:
                // immunitzat: ja no canvia
                break;
        }
    }
}
