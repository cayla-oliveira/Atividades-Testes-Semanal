package br.ufu.bingokata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BingoCardTest {

    @Test
    void deveMarcarNumeroExistenteERetornarVerdadeiro() {
        Card card = new BingoCard(List.of(5, 12, 27));

        assertTrue(card.markNumber(12));
        assertTrue(card.isMarked(12));
        assertFalse(card.isMarked(5));
        assertFalse(card.hasWon());
    }

    @Test
    void deveRetornarFalsoAoTentarMarcarNumeroAusente() {
        Card card = new BingoCard(List.of(5, 12));

        assertFalse(card.markNumber(99));
        assertEquals(false, card.getPositionsState().get(5));
    }

    @Test
    void deveDeclararVitoriaQuandoTodosOsNumerosEstiveremMarcados() {
        Card card = new BingoCard(List.of(3, 8));

        card.markNumber(3);
        card.markNumber(8);

        assertTrue(card.hasWon());
    }
}