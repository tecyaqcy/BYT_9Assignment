package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }
    // Here we test whether subtraction can go into the negatives correctly
    @Test
    void subReturnsCorretlyNegativeNumbers() {
        assertEquals(-1.5, calculator.subtract(2.0, 3.5), DELTA);
    }
    // We test whether the multiplication can get outside of the int limit and assign signs correctly
    @Test
    void multiplicationReturnsCorrectNumber() {
        assertEquals(-2147483648.0, calculator.multiply(-1073741824.0, 2.0), DELTA);
    }
    // We check wether dividing by 0 throws a correct exception
    @Test
    void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(-1073741824.0, 0));
    }
    // Check whether 0 to the power of 0 returns the correct output
    @Test
    void powerReturnsCorrectOutput() {
        assertEquals(1, calculator.power(0, 0), DELTA);
    }
    // We check if the program gives an exception correctly with negative numbers
    @Test
    void sqrtReturnsExeptionWhenNegativeNum() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-107.0));
    }
    // We check if negatives work throw the correct exception
    @ParameterizedTest
    @ValueSource(ints = { -2,-14})
    void testWithValueSource(int argument) {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(argument));
    }
}
