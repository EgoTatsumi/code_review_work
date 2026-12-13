import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator = new Calculator();

    Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(-3, 2));
    }

    @Test
    void dif() {
        assertEquals(-1, calculator.dif(2, 3));
        assertEquals(5, calculator.dif(2, -3));
    }

    @Test
    void div() {
        assertEquals(5, calculator.div(10, 2));
        assertEquals(3, calculator.div(7, 2));
        assertThrows(ArithmeticException.class, () -> calculator.div(1, 0));
    }

    @Test
    void times() {
        assertEquals(12, calculator.times(3, 4));
        assertEquals(0, calculator.times(0, 5));
    }

    @Test
    void solver() {
        assertEquals(15, calculator.solver());
        assertEquals(14, calculator.solver());
    }
}