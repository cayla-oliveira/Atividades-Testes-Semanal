package br.ufu.bingokata;

import java.util.List;

public interface Caller {
    int callNextNumber();
    List<Integer> getCalledNumbers();
    List<Card> announceWinners(List<Card> cards);
}
