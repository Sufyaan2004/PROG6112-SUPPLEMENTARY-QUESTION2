import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculationTest {

    @Test
    public void GetDiscount_WithValidData_ReturnsCorrectValue() {
        // Price = 1000. 5% discount = 50.0
        Calculation calc = new Calculation(1000);
        assertEquals(50.0, calc.GetDiscount(), 0.01); // 0.01 delta for double comparison
    }

    @Test
    public void GetTotal_WithValidData_ReturnsCorrectValue() {
        // Price = 1000. Discount = 50. VAT = 150. Total = (1000 - 50) + 150 = 1100.0
        Calculation calc = new Calculation(1000);
        assertEquals(1100.0, calc.GetTotal(), 0.01);
    }
}