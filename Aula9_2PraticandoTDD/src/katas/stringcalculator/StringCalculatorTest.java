package katas.stringcalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class StringCalculatorTest {

    private final StringCalculator calc = new StringCalculator();

    @Test
    void deveRetornarZeroParaStringVazia() {
        assertEquals(0, calc.add(""));
    }

    @Test
    void deveSomarUmOuDoisNumeros() {
        assertEquals(1, calc.add("1"));
        assertEquals(3, calc.add("1,2"));
    }

    @Test
    void deveAceitarQuebraDeLinhaComoSeparador() {
        assertEquals(6, calc.add("1\n2,3"));
    }

    @Test
    void deveAceitarDelimitadorCustomizadoEIgnorarMaioresQueMil() {
        assertEquals(3, calc.add("//;\n1;2"));
        assertEquals(2, calc.add("2,1001"));
    }

    @Test
    void deveLancarExcecaoParaNumerosNegativos() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> calc.add("1,-2,-5"));
        assertEquals("Números negativos não são permitidos: -2, -5", ex.getMessage());
    }
}