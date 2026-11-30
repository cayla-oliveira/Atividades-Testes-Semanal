package kata1;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class RomanNumeralsTest {

    private RomanNumerals conversor;

    @BeforeEach
    void preparar() {
        conversor = new RomanNumerals();
    }

    @ParameterizedTest
    @CsvSource({
        "1, I",
        "3, III",
        "4, IV",
        "9, IX",
        "40, XL",
        "90, XC",
        "400, CD",
        "900, CM",
        "1066, MLXVI",
        "1989, MCMLXXXIX",
        "3999, MMMCMXCIX"
    })
    @DisplayName("Deve converter números arábicos válidos para romanos")
    void deveConverterArabicoParaRomano(int numero, String romanoEsperado) {
        assertThat(conversor.paraRomano(numero), is(equalTo(romanoEsperado)));
    }

    @ParameterizedTest
    @CsvSource({
        "I, 1",
        "III, 3",
        "IX, 9",
        "MLXVI, 1066",
        "MCMLXXXIX, 1989",
        "mcmlxxxix, 1989"
    })
    @DisplayName("Deve converter algarismos romanos válidos para arábicos")
    void deveConverterRomanoParaArabico(String romano, int numeroEsperado) {
        assertThat(conversor.paraArabico(romano), is(equalTo(numeroEsperado)));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -50, 4000, 10000})
    @DisplayName("Deve lançar exceção para números arábicos fora do intervalo permitido")
    void deveFalharParaNumeroForaDoIntervalo(int numeroInvalido) {
        assertThrows(IllegalArgumentException.class, () -> conversor.paraRomano(numeroInvalido));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "IIII", "VV", "LL", "DD", "IL", "IC", "XM", "XXC", "ABC", "123"})
    @DisplayName("Deve lançar exceção para entradas romanas inválidas ou fora das regras")
    void deveFalharParaRomanoInvalido(String romanoInvalido) {
        assertThrows(IllegalArgumentException.class, () -> conversor.paraArabico(romanoInvalido));
    }

    @Test
    @DisplayName("Deve manter consistência na conversão de ida e volta")
    void deveManterIdaEVoltaConsistente() {
        int original = 2026;
        String romano = conversor.paraRomano(original);
        assertThat(conversor.paraArabico(romano), is(equalTo(original)));
    }
}