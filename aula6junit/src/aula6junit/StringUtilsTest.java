package aula6junit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testes de Manipulação de Strings")
class StringUtilsTest {

    private StringUtils stringUtils;

    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils();
    }

    @Test
    @DisplayName("Deve inverter strings corretamente e lançar exceção para nulo")
    void testReverse() {
        assertAll("Inversão de texto",
            () -> assertEquals("avaJ", stringUtils.reverse("Java")),
            () -> assertEquals("", stringUtils.reverse("")),
            () -> assertThrows(IllegalArgumentException.class, () -> stringUtils.reverse(null))
        );
    }

    @Test
    @DisplayName("Deve identificar palíndromos e strings comuns")
    void testIsPalindrome() {
        assertAll("Verificação de palíndromo",
            () -> assertTrue(stringUtils.isPalindrome("radar")),
            () -> assertTrue(stringUtils.isPalindrome("A base do teto desaba")),
            () -> assertFalse(stringUtils.isPalindrome("junit")),
            () -> assertFalse(stringUtils.isPalindrome(null))
        );
    }

    @Test
    @DisplayName("Deve contar vogais em diferentes entradas")
    void testCountVowels() {
        assertAll("Contagem de vogais",
            () -> assertEquals(3, stringUtils.countVowels("Eclipse")),
            () -> assertEquals(0, stringUtils.countVowels("12345")),
            () -> assertEquals(0, stringUtils.countVowels(null))
        );
    }
}
