package katas.fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @ParameterizedTest
    @CsvSource({
        "1, 1",
        "2, 2",
        "3, Fizz",
        "5, Buzz",
        "6, Fizz",
        "10, Buzz",
        "15, FizzBuzz",
        "30, FizzBuzz"
    })
    void deveConverterNumeroParaFizzBuzz(int entrada, String esperado) {
        assertEquals(esperado, fizzBuzz.converter(entrada));
    }

    @Test
    void deveGerarSequenciaAte15() {
        List<String> seq = fizzBuzz.gerarAte(15);
        assertEquals(15, seq.size());
        assertEquals("FizzBuzz", seq.get(14));
    }

    @Test
    void deveRejeitarNumeroMenorOuIgualAZero() {
        assertThrows(IllegalArgumentException.class, () -> fizzBuzz.converter(0));
    }
}
