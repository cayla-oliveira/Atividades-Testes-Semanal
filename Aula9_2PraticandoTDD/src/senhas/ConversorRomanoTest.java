package romanos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ConversorRomanoTest {

    private ConversorRomano conversor;

    @BeforeEach
    void setUp() {
        conversor = new ConversorRomano();
    }

    @ParameterizedTest
    @CsvSource({
        "1, I",
        "4, IV",
        "9, IX",
        "40, XL",
        "90, XC",
        "159, CLIX",
        "400, CD",
        "900, CM",
        "2010, MMX",
        "2024, MMXXIV"
    })
    void deveConverterArabicoParaRomano(int arabico, String romanoEsperado) {
        assertEquals(romanoEsperado, conversor.paraRomano(arabico));
    }

    @ParameterizedTest
    @CsvSource({
        "I, 1",
        "V, 5",
        "XL, 40",
        "CLIX, 159",
        "MMX, 2010",
        "MMXXIV, 2024"
    })
    void deveConverterRomanoParaArabico(String romano, int arabicoEsperado) {
        assertEquals(arabicoEsperado, conversor.paraArabico(romano));
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, -5, 4000 })
    void deveLancarExcecaoParaArabicoForaDaFaixa(int invalido) {
        assertThrows(IllegalArgumentException.class, () -> conversor.paraRomano(invalido));
    }

    @ParameterizedTest
    @ValueSource(strings = { "", "XLAC", "IIII", "VV", "IC" })
    void deveLancarExcecaoParaRomanoInvalido(String invalido) {
        assertThrows(IllegalArgumentException.class, () -> conversor.paraArabico(invalido));
    }
}