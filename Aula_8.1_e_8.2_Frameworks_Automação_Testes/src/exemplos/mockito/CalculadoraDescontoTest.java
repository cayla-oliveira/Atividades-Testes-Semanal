package exemplos.mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CalculadoraDescontoTest {

    @Mock
    private ServicoTaxa servicoTaxa;

    @InjectMocks
    private CalculadoraDesconto calculadora;

    @Test
    void deveCalcularPrecoComDescontoUsandoMock() {
        when(servicoTaxa.buscarPercentagemDesconto("VIP10")).thenReturn(0.10);

        double resultado = calculadora.calcularPrecoFinal(200.0, "VIP10");

        assertEquals(180.0, resultado, 0.001);
        verify(servicoTaxa).buscarPercentagemDesconto("VIP10");
    }
}