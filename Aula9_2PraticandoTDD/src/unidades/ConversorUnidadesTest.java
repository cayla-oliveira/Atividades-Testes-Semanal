package unidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ConversorUnidadesTest {

    private ConversorUnidades conversor;

    @BeforeEach
    void setUp() {
        conversor = new ConversorUnidades();
    }

    @ParameterizedTest
    @CsvSource({
        "1.0, km, m, 1000.0",
        "100.0, cm, m, 1.0",
        "1.0, mi, km, 1.609344",
        "12.0, in, cm, 30.48"
    })
    void deveConverterComprimentos(double valor, String origem, String destino, double esperado) {
        assertEquals(esperado, conversor.converterComprimento(valor, origem, destino), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
        "2.0, kg, g, 2000.0",
        "1.0, lb, kg, 0.45359237",
        "16.0, oz, lb, 1.0",
        "500.0, g, kg, 0.5"
    })
    void deveConverterPesos(double valor, String origem, String destino, double esperado) {
        assertEquals(esperado, conversor.converterPeso(valor, origem, destino), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
        "0.0, C, F, 32.0",
        "100.0, C, F, 212.0",
        "273.15, K, C, 0.0",
        "68.0, F, C, 20.0"
    })
    void deveConverterTemperaturas(double valor, String origem, String destino, double esperado) {
        assertEquals(esperado, conversor.converterTemperatura(valor, origem, destino), 0.001);
    }

    @Test
    void deveLancarExcecaoParaUnidadesInexistentesOuAbaixoDoZeroAbsoluto() {
        assertThrows(IllegalArgumentException.class, () -> conversor.converterComprimento(10.0, "m", "kg"));
        assertThrows(IllegalArgumentException.class, () -> conversor.converterPeso(10.0, "kg", "C"));
        assertThrows(IllegalArgumentException.class, () -> conversor.converterTemperatura(-300.0, "C", "K"));
    }
}
