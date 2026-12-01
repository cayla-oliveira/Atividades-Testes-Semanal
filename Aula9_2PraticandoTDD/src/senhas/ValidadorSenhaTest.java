package senhas;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ValidadorSenhaTest {

    private ValidadorSenha validador;

    @BeforeEach
    void setUp() {
        validador = new ValidadorSenha();
    }

    @ParameterizedTest
    @ValueSource(strings = { "Senha@123", "Forte#2026", "Abcdef1$" })
    void deveAceitarSenhasValidas(String senha) {
        assertTrue(validador.validar(senha));
    }

    @Test
    void deveRejeitarSenhaNulaOuMenorQue8Caracteres() {
        assertFalse(validador.validar(null));
        assertFalse(validador.validar("Ab1@xyz"));
    }

    @Test
    void deveRejeitarSenhaSemMaiuscula() {
        assertFalse(validador.validar("senha@123"));
    }

    @Test
    void deveRejeitarSenhaSemMinuscula() {
        assertFalse(validador.validar("SENHA@123"));
    }

    @Test
    void deveRejeitarSenhaSemNumero() {
        assertFalse(validador.validar("Senha@Abc"));
    }

    @Test
    void deveRejeitarSenhaSemCaractereEspecial() {
        assertFalse(validador.validar("Senha1234"));
    }

    @Test
    void deveRejeitarSenhaComEspacoEmBranco() {
        assertFalse(validador.validar("Senha @123"));
    }
}
