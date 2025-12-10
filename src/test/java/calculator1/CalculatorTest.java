package calculator1;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {

        @Test
        public void testAddition() {
            Calculator calculator = new Calculator();
            int result = calculator.add(2, 3);
            assertEquals(5, result, "2 + 3 doit être égal à 5");
        }
        @Test
        public void testDivision() {
            Calculator calculator = new Calculator();
            int result = calculator.divide(4, 2);
            assertEquals(2, result, "4 / 2 doit être égal à 2");
        }
    }
