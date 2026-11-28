package aula6junit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testes da Calculadora Estendida")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Soma com inteiros, decimais e negativos")
    void testAdd() {
        assertAll("Cenários de soma",
            () -> assertEquals(60, calculator.add(10, 50), 0.0001),
            () -> assertEquals(7.5, calculator.add(2.2, 5.3), 0.0001),
            () -> assertEquals(-15, calculator.add(-10, -5), 0.0001),
            () -> assertEquals(Double.MAX_VALUE, calculator.add(Double.MAX_VALUE, 0), 0.0001)
        );
    }

    @Test
    @DisplayName("Subtração com valores positivos e negativos")
    void testSubtract() {
        assertAll("Cenários de subtração",
            () -> assertEquals(5, calculator.subtract(10, 5), 0.0001),
            () -> assertEquals(-15, calculator.subtract(-10, 5), 0.0001),
            () -> assertEquals(1.5, calculator.subtract(4.0, 2.5), 0.0001)
        );
    }

    @Test
    @DisplayName("Multiplicação por zero, negativos e decimais")
    void testMultiply() {
        assertAll("Cenários de multiplicação",
            () -> assertEquals(20, calculator.multiply(4, 5), 0.0001),
            () -> assertEquals(0, calculator.multiply(99, 0), 0.0001),
            () -> assertEquals(-12, calculator.multiply(-3, 4), 0.0001),
            () -> assertEquals(6.25, calculator.multiply(2.5, 2.5), 0.0001)
        );
    }

    @Test
    @DisplayName("Divisão válida e exceção na divisão por zero")
    void testDivide() {
        assertEquals(5, calculator.divide(10, 2), 0.0001);
        assertEquals(-2.5, calculator.divide(-5, 2), 0.0001);

        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

    @Test
    @DisplayName("Potenciação com expoente positivo, zero e negativo")
    void testPower() {
        assertAll("Cenários de potenciação",
            () -> assertEquals(8, calculator.power(2, 3), 0.0001),
            () -> assertEquals(1, calculator.power(5, 0), 0.0001),
            () -> assertEquals(0.25, calculator.power(2, -2), 0.0001)
        );
    }

    @Test
    @DisplayName("Raiz quadrada válida, limite zero e exceção para negativo")
    void testSquareRoot() {
        assertEquals(4, calculator.squareRoot(16), 0.0001);
        assertEquals(0, calculator.squareRoot(0), 0.0001);
        assertEquals(1.5, calculator.squareRoot(2.25), 0.0001);

        assertThrows(IllegalArgumentException.class, () -> calculator.squareRoot(-9));
    }

    @Test
    @Disabled("Exemplo de teste desativado conforme conteúdo da aula")
    void testFutureFeature() {
        assertEquals(0, calculator.add(0, 0));
    }
}
