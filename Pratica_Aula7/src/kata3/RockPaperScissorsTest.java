package kata3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import kata3.RockPaperScissors.Jogada;
import kata3.RockPaperScissors.Resultado;

class RockPaperScissorsTest {

    private final RockPaperScissors jogo = new RockPaperScissors();

    @ParameterizedTest
    @EnumSource(Jogada.class)
    @DisplayName("Deve resultar em empate quando ambos escolhem a mesma jogada")
    void deveEmpatarParaJogadasIguais(Jogada jogada) {
        assertEquals(Resultado.EMPATE, jogo.jogar(jogada, jogada));
    }

    @ParameterizedTest
    @CsvSource({
        "PEDRA, TESOURA, JOGADOR_1_VENCE",
        "TESOURA, PAPEL, JOGADOR_1_VENCE",
        "PAPEL, PEDRA, JOGADOR_1_VENCE",
        "TESOURA, PEDRA, JOGADOR_2_VENCE",
        "PAPEL, TESOURA, JOGADOR_2_VENCE",
        "PEDRA, PAPEL, JOGADOR_2_VENCE"
    })
    @DisplayName("Deve determinar corretamente o vencedor de cada combinação")
    void deveDeterminarVencedor(Jogada j1, Jogada j2, Resultado esperado) {
        assertEquals(esperado, jogo.jogar(j1, j2));
    }

    @Test
    @DisplayName("Deve lançar exceção se alguma jogada for nula")
    void deveFalharParaJogadaNula() {
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(null, Jogada.PEDRA));
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(Jogada.PAPEL, null));
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(null, null));
    }
}