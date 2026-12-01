package exemplos.mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExemplosAvancadosMockitoTest {

    @Mock
    private ServicoTaxa servicoTaxa;

    @InjectMocks
    private CalculadoraDesconto calculadora;

    @Test
    void devePropagarExcecaoQuandoServicoFalhar() {
        when(servicoTaxa.buscarPercentagemDesconto("ERRO"))
                .thenThrow(new IllegalStateException("Serviço indisponível"));

        assertThrows(IllegalStateException.class,
                () -> calculadora.calcularPrecoFinal(100.0, "ERRO"));

        verify(servicoTaxa, times(1)).buscarPercentagemDesconto("ERRO");
    }

    @Test
    void deveUsarSpyEmListaRealSemPerderComportamentoPadrao() {
        List<String> listaReal = new ArrayList<>();
        List<String> spyLista = spy(listaReal);

        spyLista.add("item1");
        when(spyLista.size()).thenReturn(99);

        assertEquals("item1", spyLista.get(0));
        assertEquals(99, spyLista.size());
        verify(spyLista, never()).clear();
    }
}