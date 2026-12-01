package jogovelha;

public class JogoDaVelha {

    public enum Estado {
        EM_ANDAMENTO,
        VITORIA_X,
        VITORIA_O,
        EMPATE
    }

    private final char[][] tabuleiro = new char[3][3];
    private char jogadorAtual = 'X';
    private Estado estado = Estado.EM_ANDAMENTO;

    public JogoDaVelha() {
        inicializarTabuleiro();
    }

    public void inicializarTabuleiro() {
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                tabuleiro[linha][coluna] = ' ';
            }
        }
        jogadorAtual = 'X';
        estado = Estado.EM_ANDAMENTO;
    }

    public char getJogadorAtual() {
        return jogadorAtual;
    }

    public Estado getEstado() {
        return estado;
    }

    public char getCelula(int linha, int coluna) {
        validarCoordenadas(linha, coluna);
        return tabuleiro[linha][coluna];
    }

    public void jogar(int linha, int coluna) {
        if (estado != Estado.EM_ANDAMENTO) {
            throw new IllegalStateException("O jogo já terminou");
        }
        validarCoordenadas(linha, coluna);
        if (tabuleiro[linha][coluna] != ' ') {
            throw new IllegalArgumentException("Posição já ocupada");
        }

        tabuleiro[linha][coluna] = jogadorAtual;

        if (haVencedor(jogadorAtual)) {
            estado = (jogadorAtual == 'X') ? Estado.VITORIA_X : Estado.VITORIA_O;
        } else if (tabuleiroCheio()) {
            estado = Estado.EMPATE;
        } else {
            jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
        }
    }

    private void validarCoordenadas(int linha, int coluna) {
        if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
            throw new IllegalArgumentException("Coordenadas devem estar entre 0 e 2");
        }
    }

    private boolean haVencedor(char jogador) {
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[i][0] == jogador && tabuleiro[i][1] == jogador && tabuleiro[i][2] == jogador) {
                return true;
            }
            if (tabuleiro[0][i] == jogador && tabuleiro[1][i] == jogador && tabuleiro[2][i] == jogador) {
                return true;
            }
        }
        if (tabuleiro[0][0] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][2] == jogador) {
            return true;
        }
        if (tabuleiro[0][2] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][0] == jogador) {
            return true;
        }
        return false;
    }

    private boolean tabuleiroCheio() {
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                if (tabuleiro[linha][coluna] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}