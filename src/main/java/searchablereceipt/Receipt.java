package searchablereceipt;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {

    private ProductsDB productsDB;
    private BigDecimal total = BigDecimal.ZERO;
    private boolean closed = false;

    // la base de dades s'injecta amb un setter per poder-la substituir als tests
    public void setProductsDB(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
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

    public BigDecimal getTotal() {
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
