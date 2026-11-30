package kata4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class BingoGame {

    public static final int MIN_NUMERO = 1;
    public static final int MAX_NUMERO = 75;
    public static final int TAMANHO_GRADE = 5;
    public static final String ESPACO_FREE = "FREE";

    private static final int[][] LIMITES_COLUNAS = {
        {1, 15},   // B
        {16, 30},  // I
        {31, 45},  // N
        {46, 60},  // G
        {61, 75}   // O
    };

    private final List<Integer> globoDeNumeros;
    private final Set<Integer> numerosSorteados;
    private final Random random;

    public BingoGame() {
        this(new Random());
    }

    public BingoGame(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("O gerador aleatório não pode ser nulo.");
        }
        this.random = random;
        this.globoDeNumeros = new ArrayList<>();
        for (int i = MIN_NUMERO; i <= MAX_NUMERO; i++) {
            this.globoDeNumeros.add(i);
        }
        Collections.shuffle(this.globoDeNumeros, this.random);
        this.numerosSorteados = new HashSet<>();
    }

    public int chamarNumero() {
        if (numerosSorteados.size() >= MAX_NUMERO || globoDeNumeros.isEmpty()) {
            throw new IllegalStateException("Todos os números de 1 a 75 já foram sorteados.");
        }
        int numero = globoDeNumeros.remove(globoDeNumeros.size() - 1);
        numerosSorteados.add(numero);
        return numero;
    }

    public Set<Integer> getNumerosSorteados() {
        return Collections.unmodifiableSet(numerosSorteados);
    }

    public String[][] gerarCartela() {
        String[][] cartela = new String[TAMANHO_GRADE][TAMANHO_GRADE];

        for (int coluna = 0; coluna < TAMANHO_GRADE; coluna++) {
            int min = LIMITES_COLUNAS[coluna][0];
            int max = LIMITES_COLUNAS[coluna][1];

            List<Integer> disponiveis = new ArrayList<>();
            for (int valor = min; valor <= max; valor++) {
                disponiveis.add(valor);
            }
            Collections.shuffle(disponiveis, random);

            for (int linha = 0; linha < TAMANHO_GRADE; linha++) {
                if (linha == 2 && coluna == 2) {
                    cartela[linha][coluna] = ESPACO_FREE;
                } else {
                    cartela[linha][coluna] = String.valueOf(disponiveis.get(linha));
                }
            }
        }

        return cartela;
    }

    public boolean verificarVencedor(String[][] cartela) {
        validarCartela(cartela);

        for (int linha = 0; linha < TAMANHO_GRADE; linha++) {
            for (int coluna = 0; coluna < TAMANHO_GRADE; coluna++) {
                String celula = cartela[linha][coluna];
                if (!ESPACO_FREE.equals(celula)) {
                    int valor = Integer.parseInt(celula);
                    if (!numerosSorteados.contains(valor)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private void validarCartela(String[][] cartela) {
        if (cartela == null || cartela.length != TAMANHO_GRADE) {
            throw new IllegalArgumentException("A cartela deve ser uma grade 5x5 válida.");
        }
        for (int linha = 0; linha < TAMANHO_GRADE; linha++) {
            if (cartela[linha] == null || cartela[linha].length != TAMANHO_GRADE) {
                throw new IllegalArgumentException("A cartela deve ser uma grade 5x5 válida.");
            }
        }
    }
}