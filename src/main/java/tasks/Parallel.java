package tasks;

public class Parallel extends Composed implements Task {

    @Override
    public int durationInDays() {
        int days = 0;
        for (Task subtask : subtasks) {
            days = Math.max(days, subtask.durationInDays());
        }
        return days;
    }
}
