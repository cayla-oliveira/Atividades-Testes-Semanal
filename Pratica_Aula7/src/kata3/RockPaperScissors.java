package kata3;

public class RockPaperScissors {

    public enum Jogada {
        PEDRA,
        PAPEL,
        TESOURA;

        public boolean ganhaDe(Jogada outra) {
            return (this == PEDRA && outra == TESOURA)
                    || (this == TESOURA && outra == PAPEL)
                    || (this == PAPEL && outra == PEDRA);
        }
    }

    public enum Resultado {
        EMPATE,
        JOGADOR_1_VENCE,
        JOGADOR_2_VENCE
    }

    public Resultado jogar(Jogada jogador1, Jogada jogador2) {
        if (jogador1 == null || jogador2 == null) {
            throw new IllegalArgumentException("As jogadas dos jogadores não podem ser nulas.");
        }

        if (jogador1 == jogador2) {
            return Resultado.EMPATE;
        }

        if (jogador1.ganhaDe(jogador2)) {
            return Resultado.JOGADOR_1_VENCE;
        }

        return Resultado.JOGADOR_2_VENCE;
    }
}