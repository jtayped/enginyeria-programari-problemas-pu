package tasks;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SequentialTest {

    private Sequential sequential;

    @BeforeEach
    void setUp() {
        sequential = new Sequential();
    }

    @Test
    void cost_and_duration_are_the_sum() {
        sequential.addSubtask(new Simple(new BigDecimal("100.00"), 2));
        sequential.addSubtask(new Simple(new BigDecimal("50.50"), 5));
        sequential.addSubtask(new Simple(new BigDecimal("20.00"), 1));
        assertEquals(new BigDecimal("170.50"), sequential.costInEuros());
        assertEquals(8, sequential.durationInDays());
    }

    @Test
    void with_a_parallel_subtask() {
        Parallel parallel = new Parallel();
        parallel.addSubtask(new Simple(new BigDecimal("10.00"), 4));
        parallel.addSubtask(new Simple(new BigDecimal("20.00"), 6));
        sequential.addSubtask(parallel);
        sequential.addSubtask(new Simple(new BigDecimal("5.00"), 1));
        assertEquals(new BigDecimal("35.00"), sequential.costInEuros());
        assertEquals(7, sequential.durationInDays());
    }
}
