package tasks;

import java.math.BigDecimal;

public class Simple implements Task {

    private final BigDecimal euros;
    private final int days;

    public Simple(BigDecimal euros, int days) {
        this.euros = euros;
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return euros;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}
