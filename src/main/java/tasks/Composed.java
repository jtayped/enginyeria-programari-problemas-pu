package tasks;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Composed implements Task {

    protected final List<Task> subtasks = new ArrayList<>();

    public void addSubtask(Task subtask) {
        subtasks.add(subtask);
    }

    @Override
    public BigDecimal costInEuros() {
        BigDecimal cost = BigDecimal.ZERO;
        for (Task subtask : subtasks) {
            cost = cost.add(subtask.costInEuros());
        }
        return cost;
    }
}
