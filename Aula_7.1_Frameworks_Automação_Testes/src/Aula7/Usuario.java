package Aula7;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.Deque;
import java.util.Objects;

public class Usuario {

    private static final int MAX_FALHAS = 3;
    private static final Duration JANELA_FALHAS = Duration.ofSeconds(30);
    private static final Duration TEMPO_BLOQUEIO = Duration.ofMinutes(1);

    private String nome;
    private String email;
    private String senhaHash;

    private final Deque<Instant> falhasRecentes = new ArrayDeque<>();
    private Instant bloqueadoAte;

    public Usuario() {
    }

    public Usuario(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio.");
        }
        if (!nome.matches("[A-Za-zÀ-ÖØ-öø-ÿ]+( [A-Za-zÀ-ÖØ-öø-ÿ]+)*")) {
            throw new IllegalArgumentException("Nome deve conter apenas letras e espaços entre palavras.");
        }
    }

    public static void validarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail não pode ser nulo ou vazio.");
        }
        if (!email.matches("^[A-Za-z0-9._]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("E-mail inválido. Esperado: usuario@dominio.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia.");
        }
        this.senhaHash = gerarHash(senha, "SHA-256");
    }

    public String gerarHash(String senha, String algoritmo) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia.");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance(algoritmo);
            byte[] hashBytes = digest.digest(senha.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException("Algoritmo de hash desconhecido: " + algoritmo, e);
        }
    }

    public boolean autenticar(String senha) {
        return autenticar(senha, "SHA-256");
    }

    public boolean autenticar(String senha, String algoritmo) {
        Instant agora = Instant.now();

        if (bloqueadoAte != null) {
            if (agora.isBefore(bloqueadoAte)) {
                throw new ExceededAttemptsException("Limite de tentativas excedido. Aguarde 1 minuto.");
            }
            bloqueadoAte = null;
            falhasRecentes.clear();
        }

        while (!falhasRecentes.isEmpty() && Duration.between(falhasRecentes.peekFirst(), agora).compareTo(JANELA_FALHAS) > 0) {
            falhasRecentes.pollFirst();
        }

        String hashTentativa = gerarHash(senha, algoritmo);
        boolean ok = Objects.equals(this.senhaHash, hashTentativa);

        if (ok) {
            falhasRecentes.clear();
            return true;
        }

        falhasRecentes.addLast(agora);
        if (falhasRecentes.size() > MAX_FALHAS) {
            bloqueadoAte = agora.plus(TEMPO_BLOQUEIO);
            throw new ExceededAttemptsException("4 ou mais tentativas inválidas em 30s. Bloqueado por 1 minuto.");
        }

        return false;
    }
}