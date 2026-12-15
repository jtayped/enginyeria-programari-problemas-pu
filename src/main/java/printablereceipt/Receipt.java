package printablereceipt;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private static class Line {
        private final String productID;
        private final int numUnits;

        Line(String productID, int numUnits) {
            this.productID = productID;
            this.numUnits = numUnits;
        }
    }

    private ProductsDB productsDB;
    private ReceiptPrinter printer;
    private final List<Line> lines = new ArrayList<>();
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    // les dues dependències s'injecten amb setters per poder-les substituir als tests
    public void setProductsDB(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void setPrinter(ReceiptPrinter printer) {
        this.printer = printer;
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        BigDecimal pricePerUnit = productsDB.getProduct(productID).getPrice();
        subtotal = subtotal.add(pricePerUnit.multiply(BigDecimal.valueOf(numUnits)));
        lines.add(new Line(productID, numUnits));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        taxes = subtotal.multiply(percent).divide(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal.add(taxes).setScale(2, RoundingMode.HALF_UP);
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException {
        if (!closed) {
            throw new IsNotClosedException("El rebut encara no està tancat");
        }
        printer.init();
        // la descripció i el preu es tornen a demanar a la base de dades
        for (Line line : lines) {
            ProductDTO product = productsDB.getProduct(line.productID);
            printer.addProduct(product.getDescription(), line.numUnits, product.getPrice());
        }
        printer.addTaxes(taxes);
        printer.print(getTotal());
    }
}
