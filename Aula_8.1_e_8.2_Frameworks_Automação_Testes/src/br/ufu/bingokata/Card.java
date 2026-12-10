package br.ufu.bingokata;

import java.util.Map;

public interface Card {
    boolean markNumber(int number);
    boolean isMarked(int number);
    boolean hasWon();
    Map<Integer, Boolean> getPositionsState();
}
