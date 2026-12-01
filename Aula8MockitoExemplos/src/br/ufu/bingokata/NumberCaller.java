package br.ufu.bingokata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class NumberCaller implements Caller {
    private final Iterator<Integer> drawSequence;
    private final List<Integer> calledNumbers = new ArrayList<>();

    public NumberCaller(List<Integer> drawSequence) {
        this.drawSequence = drawSequence.iterator();
    }

    @Override
    public int callNextNumber() {
        if (!drawSequence.hasNext()) {
            throw new IllegalStateException("Não há mais números para sortear.");
        }
        int next = drawSequence.next();
        calledNumbers.add(next);
        return next;
    }

    @Override
    public List<Integer> getCalledNumbers() {
        return Collections.unmodifiableList(calledNumbers);
    }

    @Override
    public List<Card> announceWinners(List<Card> cards) {
        List<Card> winners = new ArrayList<>();
        for (Card card : cards) {
            if (card.hasWon()) {
                winners.add(card);
            }
        }
        return winners;
    }
}