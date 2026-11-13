import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {
    @Test
    void memberGetsDiscount() {
        PriceCalculator calculator = new PriceCalculator();
        double result = calculator.calculate(10000, true);
        assertEquals(9000, result, 0.001);
    }
}
