package kata4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BingoGameTest {

    private BingoGame jogo;

    @BeforeEach
    void preparar() {
        jogo = new BingoGame();
    }

    @Test
    @DisplayName("Deve sortear números entre 1 e 75 sem repetir nas 75 chamadas")
    void deveSortearSemRepeticaoEm75Chamadas() {
        Set<Integer> sorteados = new HashSet<>();

        for (int i = 0; i < 75; i++) {
            int numero = jogo.chamarNumero();
            assertTrue(numero >= 1 && numero <= 75, "Número fora do intervalo 1..75: " + numero);
            assertTrue(sorteados.add(numero), "Número repetido sorteado: " + numero);
        }

        assertEquals(75, sorteados.size());
    }

    @Test
    @DisplayName("Deve lançar exceção ao chamar número após os 75 já sorteados")
    void deveFalharAoExceder75Chamadas() {
        for (int i = 0; i < 75; i++) {
            jogo.chamarNumero();
        }
        assertThrows(IllegalStateException.class, () -> jogo.chamarNumero());
    }

    @Test
    @DisplayName("Deve gerar cartela 5x5 com FREE no centro, valores únicos e faixas corretas por coluna")
    void deveGerarCartelaValida() {
        String[][] cartela = jogo.gerarCartela();
        Set<String> valoresUnicos = new HashSet<>();

        assertEquals("FREE", cartela[2][2]);

        int[][] limites = {
            {1, 15},
            {16, 30},
            {31, 45},
            {46, 60},
            {61, 75}
        };

        for (int linha = 0; linha < 5; linha++) {
            for (int coluna = 0; coluna < 5; coluna++) {
                String celula = cartela[linha][coluna];
                assertTrue(valoresUnicos.add(celula), "Espaço duplicado na cartela: " + celula);

                if (!(linha == 2 && coluna == 2)) {
                    int valor = Integer.parseInt(celula);
                    int min = limites[coluna][0];
                    int max = limites[coluna][1];
                    assertTrue(valor >= min && valor <= max,
                            "Valor " + valor + " fora da coluna " + coluna + " (" + min + ".." + max + ")");
                }
            }
        }

        assertEquals(25, valoresUnicos.size());
    }

    @Test
    @DisplayName("Deve considerar vencedor apenas quando todos os números da cartela foram sorteados")
    void deveVerificarVencedorCorretamente() {
        String[][] cartela = jogo.gerarCartela();

        // Antes de sortear todos os números, não deve vencer
        assertFalse(jogo.verificarVencedor(cartela));

        // Sorteia os 75 números para garantir que todos os números da cartela estejam presentes
        for (int i = 0; i < 75; i++) {
            jogo.chamarNumero();
        }

        assertTrue(jogo.verificarVencedor(cartela));
    }

    @Test
    @DisplayName("Deve lançar exceção para cartela nula ou inválida")
    void deveFalharParaCartelaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> jogo.verificarVencedor(null));
        assertThrows(IllegalArgumentException.class, () -> jogo.verificarVencedor(new String[3][3]));
    }
}