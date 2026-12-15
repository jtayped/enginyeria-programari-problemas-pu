package searchablereceipt;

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

    // doble de la base de dades: guarda els preus en un map
    private static class ProductsDBDouble implements ProductsDB {

        private final Map<String, BigDecimal> prices = new HashMap<>();

        public void addProduct(String productID, BigDecimal price) {
            prices.put(productID, price);
        }

        @Override
        public BigDecimal getPrice(String productID) throws DoesNotExistException {
            if (!prices.containsKey(productID)) {
                throw new DoesNotExistException("No existeix el producte " + productID);
            }
            return prices.get(productID);
        }
    }

    @BeforeEach
    void setUp() {
        ProductsDBDouble productsDB = new ProductsDBDouble();
        productsDB.addProduct(BREAD, new BigDecimal("1.50"));
        productsDB.addProduct(MILK, new BigDecimal("0.95"));
        receipt = new Receipt();
        receipt.setProductsDB(productsDB);
    }

    @Test
    void new_receipt_total_is_zero() {
        assertEquals(new BigDecimal("0.00"), receipt.getTotal());
    }

    @Test
    void total_with_several_lines() throws IsClosedException, DoesNotExistException {
        receipt.addLine(BREAD, 2);
        receipt.addLine(MILK, 4);
        receipt.addLine(BREAD, 1);
        assertEquals(new BigDecimal("8.30"), receipt.getTotal());
    }

    @Test
    void total_with_taxes() throws IsClosedException, DoesNotExistException {
        receipt.addLine(BREAD, 2);
        receipt.addLine(MILK, 4);
        receipt.addTaxes(new BigDecimal("10"));
        assertEquals(new BigDecimal("7.48"), receipt.getTotal());
    }

    @Test
    void product_not_in_db_throws() throws IsClosedException, DoesNotExistException {
        receipt.addLine(BREAD, 1);
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("P999", 1));
        assertEquals(new BigDecimal("1.50"), receipt.getTotal());
    }

    @Test
    void closed_receipt_rejects_changes() throws IsClosedException, DoesNotExistException {
        receipt.addLine(BREAD, 2);
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(MILK, 1));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
        assertEquals(new BigDecimal("3.30"), receipt.getTotal());
    }
}
