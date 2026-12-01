package jogovelha;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jogovelha.JogoDaVelha.Estado;

public class JogoDaVelhaTest {

    private JogoDaVelha jogo;

    @BeforeEach
    void setUp() {
        jogo = new JogoDaVelha();
    }

    @Test
    void deveInicializarTabuleiroVazioComJogadorX() {
        assertEquals('X', jogo.getJogadorAtual());
        assertEquals(Estado.EM_ANDAMENTO, jogo.getEstado());
        assertEquals(' ', jogo.getCelula(0, 0));
    }

    @Test
    void deveAlternarJogadoresAposJogadaValida() {
        jogo.jogar(0, 0);
        assertEquals('X', jogo.getCelula(0, 0));
        assertEquals('O', jogo.getJogadorAtual());

        jogo.jogar(1, 1);
        assertEquals('O', jogo.getCelula(1, 1));
        assertEquals('X', jogo.getJogadorAtual());
    }

    @Test
    void deveRejeitarJogadaEmPosicaoOcupadaOuForaDoTabuleiro() {
        jogo.jogar(0, 0);
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(0, 0));
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(3, 0));
    }

    @Test
    void deveDetectarVitoriaNaLinha() {
        jogo.jogar(0, 0); // X
        jogo.jogar(1, 0); // O
        jogo.jogar(0, 1); // X
        jogo.jogar(1, 1); // O
        jogo.jogar(0, 2); // X vence

        assertEquals(Estado.VITORIA_X, jogo.getEstado());
    }

    @Test
    void deveDetectarVitoriaNaDiagonal() {
        jogo.jogar(0, 0); // X
        jogo.jogar(0, 1); // O
        jogo.jogar(1, 1); // X
        jogo.jogar(0, 2); // O
        jogo.jogar(2, 2); // X vence

        assertEquals(Estado.VITORIA_X, jogo.getEstado());
    }

    @Test
    void deveDetectarEmpateQuandoTabuleiroFicaCheioSemVencedor() {
        jogo.jogar(0, 0); // X
        jogo.jogar(0, 1); // O
        jogo.jogar(0, 2); // X
        jogo.jogar(1, 1); // O
        jogo.jogar(1, 0); // X
        jogo.jogar(1, 2); // O
        jogo.jogar(2, 1); // X
        jogo.jogar(2, 0); // O
        jogo.jogar(2, 2); // X

        assertEquals(Estado.EMPATE, jogo.getEstado());
    }
}