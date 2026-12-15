package forestfire;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    private Cell cell;
    private RandomDeciderDouble randomDecider;

    // doble que contesta el que li diem en lloc de fer servir Random
    private static class RandomDeciderDouble implements RandomDecider {

        private boolean burns = false;
        private boolean grows = false;

        @Override
        public boolean burnsSpontaneously(double pBurn) {
            return burns;
        }

        @Override
        public boolean treeGrows(double pGrowth) {
            return grows;
        }
    }

    @BeforeEach
    void setUp() {
        randomDecider = new RandomDeciderDouble();
        cell = new Cell();
        cell.setRandomDecider(randomDecider);
    }

    // porta la cela a TREE fent créixer un arbre
    private void growTree() {
        randomDecider.grows = true;
        cell.step(false);
        randomDecider.grows = false;
    }

    @Test
    void new_cell_is_empty() {
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void empty_stays_empty_if_no_tree_grows() {
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void tree_grows_on_empty() {
        growTree();
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void tree_stays_tree_without_fire() {
        growTree();
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void tree_burns_with_burning_neighbour() {
        growTree();
        cell.step(true);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void tree_burns_spontaneously() {
        growTree();
        randomDecider.burns = true;
        cell.step(false);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void burning_becomes_empty() {
        growTree();
        cell.step(true);
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }
}
