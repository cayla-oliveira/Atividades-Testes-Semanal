package br.ufu.bingokata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BingoGame implements Bingo {
    private final Caller caller;
    private List<Card> cards = new ArrayList<>();
    private List<Card> currentWinners = new ArrayList<>();

    public BingoGame(Caller caller) {
        this.caller = caller;
    }

    @Override
    public void startGame(List<Card> cards) {
        this.cards = new ArrayList<>(cards);
        this.currentWinners = new ArrayList<>();
    }

    @Override
    public List<Card> playRound() {
        int drawnNumber = caller.callNextNumber();
        for (Card card : cards) {
            card.markNumber(drawnNumber);
        }
        currentWinners = caller.announceWinners(cards);
        return Collections.unmodifiableList(currentWinners);
    }

    @Override
    public boolean hasWinner() {
        return !currentWinners.isEmpty();
    }
}