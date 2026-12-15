package tasks;

import java.math.BigDecimal;

public interface Task {
    BigDecimal costInEuros();

    int durationInDays();
}
