package receipt;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    @Test
    void new_receipt_total_is_zero() {
        assertEquals(new BigDecimal("0.00"), receipt.getTotal());
    }

    @Test
    void total_with_several_lines() throws IsClosedException {
        receipt.addLine(new BigDecimal("2.50"), 4);
        receipt.addLine(new BigDecimal("1.20"), 1);
        receipt.addLine(new BigDecimal("0.35"), 2);
        assertEquals(new BigDecimal("11.90"), receipt.getTotal());
    }

    @Test
    void total_with_taxes() throws IsClosedException {
        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(new BigDecimal("24.20"), receipt.getTotal());
    }

    @Test
    void closed_receipt_rejects_changes() throws IsClosedException {
        receipt.addLine(new BigDecimal("10.00"), 1);
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(new BigDecimal("5.00"), 1));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
        // el total no ha de canviar
        assertEquals(new BigDecimal("12.10"), receipt.getTotal());
    }
}
