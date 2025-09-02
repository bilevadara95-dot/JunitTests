import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class CalculatorTests {


    @Test
    void testAdd() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3), "2 + 3 should equal 5");
    }

    @Test
    void testAddNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(-5, calculator.add(-2, -3), "-2 + -3 should equal -5");
        assertEquals(1, calculator.add(-2, 3), "-2 + 3 should equal 1");
        assertEquals(1, calculator.add(3, -2), "3 + -2 should equal 1");
    }

    @Test
    void testAddWithZero() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(5, 0), "5 + 0 should equal 5");
        assertEquals(5, calculator.add(0, 5), "0 + 5 should equal 5");
        assertEquals(0, calculator.add(0, 0), "0 + 0 should equal 0");
    }

    @Test
    void testSubtract() {
        Calculator calculator = new Calculator();
        assertEquals(1, calculator.subtract(3, 2), "3 - 2 should equal 1");
    }

    @Test
    void testSubtractNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(1, calculator.subtract(-2, -3), "-2 - -3 should equal 1");
        assertEquals(-5, calculator.subtract(-2, 3), "-2 - 3 should equal -5");
        assertEquals(5, calculator.subtract(3, -2), "3 - -2 should equal 5");
    }

    @Test
    void testSubtractZero() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.subtract(5, 0), "5 - 0 should equal 5");
        assertEquals(-5, calculator.subtract(0, 5), "0 - 5 should equal -5");
        assertEquals(0, calculator.subtract(0, 0), "0 - 0 should equal 0");
    }

    @Test
    void testSubtractEqualNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(0, calculator.subtract(5, 5), "5 - 5 should equal 0");
        assertEquals(0, calculator.subtract(-3, -3), "-3 - -3 should equal 0");
    }

    // Тесты для умножения
    @Test
    void testMultiply() {
        Calculator calculator = new Calculator();
        assertEquals(6, calculator.multiply(2, 3), "2 * 3 should equal 6");
    }

    @Test
    void testMultiplyByZero() {
        Calculator calculator = new Calculator();
        assertEquals(0, calculator.multiply(5, 0), "5 * 0 should equal 0");
        assertEquals(0, calculator.multiply(0, 5), "0 * 5 should equal 0");
    }

    @Test
    void testMultiplyNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(6, calculator.multiply(-2, -3), "-2 * -3 should equal 6");
        assertEquals(-6, calculator.multiply(2, -3), "2 * -3 should equal -6");
        assertEquals(-6, calculator.multiply(-2, 3), "-2 * 3 should equal -6");
    }

    @Test
    void testMultiplyByOne() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.multiply(5, 1), "5 * 1 should equal 5");
        assertEquals(5, calculator.multiply(1, 5), "1 * 5 should equal 5");
        assertEquals(1, calculator.multiply(1, 1), "1 * 1 should equal 1");
    }

    // Тесты для деления


    @Test
    void testDivideByZero() {
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(5, 0);
        }, "Division by zero should throw ArithmeticException");
    }

    @Test
    void testDivideNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(2.0, calculator.divide(-6, -3), "-6 / -3 should equal 2.0");
        assertEquals(-2.0, calculator.divide(6, -3), "6 / -3 should equal -2.0");
        assertEquals(-2.0, calculator.divide(-6, 3), "-6 / 3 should equal -2.0");
    }

    @Test
    void testDivideZeroByNumber() {
        Calculator calculator = new Calculator();
        assertEquals(0.0, calculator.divide(0, 5), "0 / 5 should equal 0.0");
    }


}