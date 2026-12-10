package Aula7;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;

class UsuarioDependencyInjectionTest {

    private Usuario usuario;

    UsuarioDependencyInjectionTest(TestInfo testInfo) {
        assertNotNull(testInfo.getDisplayName());
    }

    @BeforeEach
    void preparar(TestInfo info, TestReporter reporter) {
        usuario = new Usuario("Cayla Oliveira", "cayla.oliveira@exemplo.com", "Senha123");
        reporter.publishEntry("executando", info.getDisplayName());
    }

    @AfterEach
    void finalizar(TestInfo info, TestReporter reporter) {
        reporter.publishEntry("finalizado", info.getDisplayName());
    }

    @Test
    @DisplayName("Deve validar nome e e-mail corretamente")
    void deveValidarCamposValidos(TestInfo info, TestReporter reporter) {
        assertEquals("Cayla Oliveira", usuario.getNome());
        assertEquals("cayla.oliveira@exemplo.com", usuario.getEmail());
        reporter.publishEntry("teste", info.getDisplayName() + " -> OK");
    }

    @Test
    @DisplayName("Deve rejeitar nome inválido ou e-mail inválido")
    void deveRejeitarDadosInvalidos(TestReporter reporter) {
        assertThrows(IllegalArgumentException.class, () -> usuario.setNome("Cayla123"));
        assertThrows(IllegalArgumentException.class, () -> usuario.setNome(""));
        assertThrows(IllegalArgumentException.class, () -> usuario.setEmail("email_invalido"));
        reporter.publishEntry("validacao", "Entradas inválidas bloqueadas com sucesso");
    }

    @RepeatedTest(value = 4, name = "{displayName} - tentativa {currentRepetition}/{totalRepetition}")
    @DisplayName("Deve lançar ExceededAttemptsException na 4ª falha")
    void deveBloquearNaQuartaTentativaFalha(RepetitionInfo repetitionInfo, TestReporter reporter) {
        int rep = repetitionInfo.getCurrentRepetition();
        reporter.publishEntry("repeticao", rep + " de " + repetitionInfo.getTotalRepetitions());

        if (rep < 4) {
            assertFalse(usuario.autenticar("senhaErrada"));
        } else {
            assertThrows(ExceededAttemptsException.class, () -> usuario.autenticar("senhaErrada"));
        }
    }
}