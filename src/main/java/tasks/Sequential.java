package tasks;

public class Sequential extends Composed implements Task {

    @Override
    public int durationInDays() {
        int days = 0;
        for (Task subtask : subtasks) {
            days += subtask.durationInDays();
        }
        return days;
    }
}
