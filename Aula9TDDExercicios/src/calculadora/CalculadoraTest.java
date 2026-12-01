package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    @ParameterizedTest
    @CsvSource({
        "5, 2, 7",
        "4, 6, 10",
        "100, 51, 151",
        "-3, 4, 1",
        "-5, -2, -7",
        "0, 0, 0"
    })
    void deveSomarInteirosValidos(int a, int b, int esperado) {
        assertEquals(esperado, calc.somar(a, b));
    }

    @Test
    void deveSomarValoresDecimais() {
        assertEquals(5.6, calc.somar(2.5, 3.1), 0.0001);
        assertEquals(-1.25, calc.somar(-2.5, 1.25), 0.0001);
    }

    @Test
    void deveLancarExcecaoEmOverflowOuUnderflowNaSoma() {
        assertThrows(ArithmeticException.class, () -> calc.somar(Integer.MAX_VALUE, 1));
        assertThrows(ArithmeticException.class, () -> calc.somar(Integer.MIN_VALUE, -1));
    }

    @RepeatedTest(3)
    void deveRepetirSomaSimplesComSucesso() {
        assertEquals(7, calc.somar(5, 2));
    }

    @ParameterizedTest
    @CsvSource({
        "10.0, 2.0, 5.0",
        "7.5, 2.5, 3.0",
        "-9.0, 3.0, -3.0"
    })
    void deveDividirValoresValidos(double dividendo, double divisor, double esperado) {
        assertEquals(esperado, calc.dividir(dividendo, divisor), 0.0001);
    }

    @Test
    void deveLancarExcecaoAoDividirPorZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.dividir(10.0, 0.0));
    }

    @ParameterizedTest
    @CsvSource({
        "0.0, 0.0",
        "9.0, 3.0",
        "2.25, 1.5"
    })
    void deveCalcularRaizQuadradaValida(double valor, double esperado) {
        assertEquals(esperado, calc.raizQuadrada(valor), 0.0001);
    }

    @Test
    void deveLancarExcecaoParaRaizQuadradaDeNumeroNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calc.raizQuadrada(-4.0));
    }
}