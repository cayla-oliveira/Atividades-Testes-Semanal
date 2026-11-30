package kata2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class FizzBuzzTest {

    private FizzBuzz fizzBuzz;

    @BeforeEach
    void preparar() {
        fizzBuzz = new FizzBuzz();
    }

    @ParameterizedTest
    @CsvSource({
        "1, 1",
        "2, 2",
        "3, Fizz",
        "4, 4",
        "5, Buzz",
        "6, Fizz",
        "10, Buzz",
        "15, FizzBuzz",
        "30, FizzBuzz",
        "98, 98"
    })
    @DisplayName("Deve retornar Fizz, Buzz, FizzBuzz ou o número conforme as regras")
    void deveConverterNumeroCorretamente(int entrada, String esperado) {
        assertEquals(esperado, fizzBuzz.converter(entrada));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -15})
    @DisplayName("Deve lançar exceção para zero ou números negativos")
    void deveFalharParaNumeroNaoPositivo(int numeroInvalido) {
        assertThrows(IllegalArgumentException.class, () -> fizzBuzz.converter(numeroInvalido));
    }

    @Test
    @DisplayName("Deve manter o número como texto quando não for múltiplo de 3 nem de 5")
    void deveRetornarNumeroComoString() {
        assertEquals("7", fizzBuzz.converter(7));
    }
}