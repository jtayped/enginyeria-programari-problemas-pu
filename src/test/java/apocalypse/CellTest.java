package apocalypse;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    // mateix valor que RECOVERP de Cell
    private static final int RECOVERY_DAYS = 5;

    private Cell cell;
    private RandomDeciderDouble randomDecider;

    private static class RandomDeciderDouble implements RandomDecider {

        private boolean infects = false;

        @Override
        public boolean getsInfected(double pInfect) {
            return infects;
        }
    }

    @BeforeEach
    void setUp() {
        randomDecider = new RandomDeciderDouble();
        cell = new Cell();
        cell.setRandomDecider(randomDecider);
    }

    private void steps(int n, boolean hasInfectedNeighbour) {
        for (int i = 0; i < n; i++) {
            cell.step(hasInfectedNeighbour);
        }
    }

    @Test
    void new_cell_is_susceptible() {
        assertEquals(State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    void susceptible_stays_without_infection() {
        steps(10, false);
        assertEquals(State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    void infected_by_neighbour() {
        cell.step(true);
        assertEquals(State.INFECTED, cell.getState());
    }

    @Test
    void infected_spontaneously() {
        randomDecider.infects = true;
        cell.step(false);
        assertEquals(State.INFECTED, cell.getState());
    }

    @Test
    void recovers_after_recovery_period() {
        cell.step(true);
        steps(RECOVERY_DAYS - 1, false);
        assertEquals(State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(State.RECOVERED, cell.getState());
    }

    @Test
    void recovered_is_not_infected_again() {
        cell.step(true);
        steps(RECOVERY_DAYS, false);
        randomDecider.infects = true;
        steps(3, true);
        assertEquals(State.RECOVERED, cell.getState());
    }
}
