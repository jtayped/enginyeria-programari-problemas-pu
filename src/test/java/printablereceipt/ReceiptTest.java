package printablereceipt;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReceiptTest {

    private static final String BREAD = "P001";
    private static final String MILK = "P002";

    private Receipt receipt;
    private ProductsDBDouble productsDB;
    private ReceiptPrinterDouble printer;

    private static class ProductsDBDouble implements ProductsDB {

        private final Map<String, ProductDTO> products = new HashMap<>();

        public void addProduct(ProductDTO product) {
            products.put(product.getProductID(), product);
        }

        public void removeProduct(String productID) {
            products.remove(productID);
        }

        @Override
        public ProductDTO getProduct(String productID) throws DoesNotExistException {
            if (!products.containsKey(productID)) {
                throw new DoesNotExistException("No existeix el producte " + productID);
            }
            return products.get(productID);
        }
    }

    // doble de la impressora, només acumula el text perquè el test el pugui comprovar
    private static class ReceiptPrinterDouble implements ReceiptPrinter {

        private String output = "";

        @Override
        public void init() {
            output += "Acme S.A.\n";
        }

        @Override
        public void addProduct(String description, int quantity, BigDecimal price) {
            output += description + "\t" + quantity + "\t" + price + "\n";
        }

        @Override
        public void addTaxes(BigDecimal taxes) {
            output += "TAXES\t" + taxes + "\n";
        }

        @Override
        public void print(BigDecimal total) {
            output += "----------\n" + "TOTAL\t" + total + "\n";
        }

        @Override
        public String getOutput() {
            return output;
        }
    }

    @BeforeEach
    void setUp() {
        productsDB = new ProductsDBDouble();
        productsDB.addProduct(new ProductDTO(BREAD, "Pa", new BigDecimal("1.50")));
        productsDB.addProduct(new ProductDTO(MILK, "Llet", new BigDecimal("0.95")));
        printer = new ReceiptPrinterDouble();
        receipt = new Receipt();
        receipt.setProductsDB(productsDB);
        receipt.setPrinter(printer);
    }

    @Test
    void print_not_closed_receipt_throws() throws IsClosedException, DoesNotExistException {
        receipt.addLine(BREAD, 2);
        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
        assertEquals("", printer.getOutput());
    }

    @Test
    void print_receipt_with_lines() throws Exception {
        receipt.addLine(BREAD, 2);
        receipt.addLine(MILK, 4);
        receipt.addTaxes(new BigDecimal("10"));
        receipt.printReceipt();
        String expected = "Acme S.A.\n"
                + "Pa\t2\t1.50\n"
                + "Llet\t4\t0.95\n"
                + "TAXES\t0.68\n"
                + "----------\n"
                + "TOTAL\t7.48\n";
        assertEquals(expected, printer.getOutput());
    }

    @Test
    void print_with_product_no_longer_in_db_throws() throws Exception {
        receipt.addLine(BREAD, 2);
        receipt.addTaxes(new BigDecimal("10"));
        productsDB.removeProduct(BREAD);
        assertThrows(DoesNotExistException.class, () -> receipt.printReceipt());
    }

    @Test
    void add_line_with_unknown_product_throws() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("P999", 1));
    }

    @Test
    void closed_receipt_rejects_changes() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(BREAD, 1));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
    }
}
