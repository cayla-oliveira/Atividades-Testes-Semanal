package Aula7;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class UsuarioHamcrestTest {

    private Usuario usuario;

    @BeforeEach
    void preparar() {
        usuario = new Usuario("Cayla Oliveira", "cayla.oliveira@exemplo.com", "Senha123");
    }

    @Test
    void deveValidarNomeEEmail() {
        assertThat(usuario.getNome(), is(equalTo("Cayla Oliveira")));
        assertThat(usuario.getEmail(), containsString("@"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"senhaErrada", "1234", "abc"})
    void deveRejeitarSenhaInvalida(String senhaErrada) {
        assertThat(usuario.autenticar(senhaErrada), is(false));
    }

    @Test
    void deveGerarHashPreenchido() {
        String hash = usuario.gerarHash("Senha123", "SHA-256");
        assertThat(hash, is(notNullValue()));
    }

    @Test
    void deveFalharComAlgoritmoDesconhecido() {
        assertThrows(IllegalArgumentException.class,
                () -> usuario.autenticar("Senha123", "ALGORITMO_INEXISTENTE"));
    }
}