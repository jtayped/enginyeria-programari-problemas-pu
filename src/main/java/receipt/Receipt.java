package receipt;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {

    private BigDecimal total = BigDecimal.ZERO;
    private boolean closed = false;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        total = total.add(pricePerUnit.multiply(BigDecimal.valueOf(numUnits)));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        BigDecimal taxes = total.multiply(percent).divide(BigDecimal.valueOf(100));
        total = total.add(taxes);
        closed = true;
    }

    // es retorna amb dos decimals perquè és un import en euros
    public BigDecimal getTotal() {
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
