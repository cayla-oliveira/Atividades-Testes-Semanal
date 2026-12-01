package br.ufu.bingokata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NumberCallerTest {

    @Mock
    private Card vencedorMock;

    @Mock
    private Card perdedorMock;

    @Test
    void deveChamarNumerosEManterHistorico() {
        Caller caller = new NumberCaller(List.of(10, 20));

        assertEquals(10, caller.callNextNumber());
        assertEquals(20, caller.callNextNumber());
        assertEquals(List.of(10, 20), caller.getCalledNumbers());
        assertThrows(IllegalStateException.class, caller::callNextNumber);
    }

    @Test
    void deveAnunciarApenasCartoesVencedoresUsandoDubles() {
        Caller caller = new NumberCaller(List.of(1));
        when(vencedorMock.hasWon()).thenReturn(true);
        when(perdedorMock.hasWon()).thenReturn(false);

        List<Card> winners = caller.announceWinners(List.of(vencedorMock, perdedorMock));

        assertEquals(List.of(vencedorMock), winners);
        verify(vencedorMock).hasWon();
        verify(perdedorMock).hasWon();
    }
}