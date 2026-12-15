package tasks;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ParallelTest {

    private Parallel parallel;

    @BeforeEach
    void setUp() {
        parallel = new Parallel();
    }

    @Test
    void cost_is_the_sum_and_duration_the_maximum() {
        parallel.addSubtask(new Simple(new BigDecimal("100.00"), 2));
        parallel.addSubtask(new Simple(new BigDecimal("50.50"), 5));
        parallel.addSubtask(new Simple(new BigDecimal("20.00"), 1));
        assertEquals(new BigDecimal("170.50"), parallel.costInEuros());
        assertEquals(5, parallel.durationInDays());
    }

    @Test
    void with_a_sequential_subtask() {
        Sequential sequential = new Sequential();
        sequential.addSubtask(new Simple(new BigDecimal("10.00"), 4));
        sequential.addSubtask(new Simple(new BigDecimal("20.00"), 6));
        parallel.addSubtask(sequential);
        parallel.addSubtask(new Simple(new BigDecimal("5.00"), 8));
        assertEquals(new BigDecimal("35.00"), parallel.costInEuros());
        assertEquals(10, parallel.durationInDays());
    }
}
