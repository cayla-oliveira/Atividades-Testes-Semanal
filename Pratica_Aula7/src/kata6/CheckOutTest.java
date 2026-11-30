package kata6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CheckOutTest {

    private Map<String, RegraPreco> regrasPadrao;

    @BeforeEach
    void preparar() {
        regrasPadrao = Map.of(
            "A", new RegraPreco(50, 3, 130),
            "B", new RegraPreco(30, 2, 45),
            "C", new RegraPreco(20),
            "D", new RegraPreco(15)
        );
    }

    private int precoDe(String itens) {
        CheckOut co = new CheckOut(regrasPadrao);
        for (int i = 0; i < itens.length(); i++) {
            co.scan(String.valueOf(itens.charAt(i)));
        }
        return co.total();
    }

    @ParameterizedTest
    @CsvSource({
        "'', 0",
        "A, 50",
        "AB, 80",
        "CDBA, 115",
        "AA, 100",
        "AAA, 130",
        "AAAA, 180",
        "AAAAA, 230",
        "AAAAAA, 260",
        "AAAB, 160",
        "AAABB, 175",
        "AAABBD, 190",
        "DABABA, 190"
    })
    @DisplayName("Deve calcular totais incluindo promoções e itens em qualquer ordem")
    void deveCalcularTotaisCorretamente(String sequencia, int totalEsperado) {
        assertEquals(totalEsperado, precoDe(sequencia));
    }

    @Test
    @DisplayName("Deve calcular corretamente de forma incremental a cada item escaneado")
    void deveCalcularIncrementalmente() {
        CheckOut co = new CheckOut(regrasPadrao);
        assertEquals(0, co.total());

        co.scan("A");
        assertEquals(50, co.total());

        co.scan("B");
        assertEquals(80, co.total());

        co.scan("A");
        assertEquals(130, co.total());

        co.scan("A");
        assertEquals(160, co.total());

        co.scan("B");
        assertEquals(175, co.total());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "X", "Z"})
    @DisplayName("Deve lançar exceção para item nulo, vazio ou sem regra cadastrada")
    void deveFalharParaItemInvalido(String itemInvalido) {
        CheckOut co = new CheckOut(regrasPadrao);
        assertThrows(IllegalArgumentException.class, () -> co.scan(itemInvalido));
    }

    @Test
    @DisplayName("Deve lançar exceção se regras de preço forem nulas ou vazias")
    void deveFalharParaRegrasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> new CheckOut(null));
        assertThrows(IllegalArgumentException.class, () -> new CheckOut(Map.of()));
    }
}