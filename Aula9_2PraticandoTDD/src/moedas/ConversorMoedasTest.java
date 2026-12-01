package moedas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConversorMoedasTest {

    private ServicoCambio servicoCambio;
    private ConversorMoedas conversor;

    @BeforeEach
    void setUp() {
        servicoCambio = mock(ServicoCambio.class);
        conversor = new ConversorMoedas(servicoCambio);
    }

    @Test
    void deveConverterUsdParaBrlComTaxaSimulada() {
        when(servicoCambio.obterTaxaCambio(Moeda.USD, Moeda.BRL)).thenReturn(5.0);

        double resultado = conversor.converter(10.0, Moeda.USD, Moeda.BRL);

        assertEquals(50.0, resultado, 0.0001);
        verify(servicoCambio).obterTaxaCambio(Moeda.USD, Moeda.BRL);
    }

    @Test
    void deveConverterUsandoNomesAmigaveisECodigos() {
        when(servicoCambio.obterTaxaCambio(Moeda.AUD, Moeda.CLP)).thenReturn(610.5);

        double resultado = conversor.converterPorNomeOuCodigo(2.0, "Dólar Australiano", "Peso Chileno");

        assertEquals(1221.0, resultado, 0.0001);
    }

    @Test
    void deveRetornarMesmoValorQuandoMoedasForemIguais() {
        assertEquals(100.0, conversor.converter(100.0, Moeda.EUR, Moeda.EUR), 0.0001);
    }

    @Test
    void deveLancarExcecaoParaValorNegativoOuMoedaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> conversor.converter(-5.0, Moeda.USD, Moeda.BRL));
        assertThrows(IllegalArgumentException.class, () -> conversor.converterPorNomeOuCodigo(10.0, "XYZ", "BRL"));
    }
}