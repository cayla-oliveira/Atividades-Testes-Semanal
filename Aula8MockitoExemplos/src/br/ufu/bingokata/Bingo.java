package br.ufu.bingokata;

import java.util.List;

public interface Bingo {
    void startGame(List<Card> cards);
    List<Card> playRound();
    boolean hasWinner();
}