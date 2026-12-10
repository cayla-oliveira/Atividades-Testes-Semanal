package br.ufu.bingokata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BingoGameTest {

    @Mock
    private Caller callerMock;

    @Mock
    private Card cardMock;

    @InjectMocks
    private BingoGame bingoGame;

    @Test
    void deveCoordenarRodadaEMarcarNumeroNosCartoes() {
        when(callerMock.callNextNumber()).thenReturn(42);
        when(callerMock.announceWinners(List.of(cardMock))).thenReturn(List.of());

        bingoGame.startGame(List.of(cardMock));
        List<Card> winners = bingoGame.playRound();

        assertTrue(winners.isEmpty());
        assertFalse(bingoGame.hasWinner());
        verify(callerMock).callNextNumber();
        verify(cardMock).markNumber(42);
        verify(callerMock).announceWinners(List.of(cardMock));
    }

    @Test
    void deveDetectarVencedorAposRodada() {
        when(callerMock.callNextNumber()).thenReturn(7);
        when(callerMock.announceWinners(List.of(cardMock))).thenReturn(List.of(cardMock));

        bingoGame.startGame(List.of(cardMock));
        List<Card> winners = bingoGame.playRound();

        assertEquals(List.of(cardMock), winners);
        assertTrue(bingoGame.hasWinner());
    }
}