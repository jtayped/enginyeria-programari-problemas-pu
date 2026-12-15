package printablereceipt;

import java.math.BigDecimal;

public class ReceiptPrinterImpl implements ReceiptPrinter {

    private final StringBuilder output = new StringBuilder();

    @Override
    public void init() {
        output.append("Acme S.A.\n");
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        output.append(description).append("\t").append(quantity).append("\t").append(price).append("\n");
    }

    @Override
    public void addTaxes(BigDecimal taxes) {
        output.append("TAXES\t").append(taxes).append("\n");
    }

    @Override
    public void print(BigDecimal total) {
        output.append("----------\n");
        output.append("TOTAL\t").append(total).append("\n");
    }

    @Override
    public String getOutput() {
        return output.toString();
    }
}
