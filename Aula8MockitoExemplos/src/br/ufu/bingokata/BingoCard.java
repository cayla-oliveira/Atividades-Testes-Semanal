package br.ufu.bingokata;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BingoCard implements Card {
    private final Map<Integer, Boolean> positions = new LinkedHashMap<>();

    public BingoCard(List<Integer> numbers) {
        for (Integer number : numbers) {
            positions.put(number, false);
        }
    }

    @Override
    public boolean markNumber(int number) {
        if (!positions.containsKey(number)) {
            return false;
        }
        positions.put(number, true);
        return true;
    }

    @Override
    public boolean isMarked(int number) {
        return positions.getOrDefault(number, false);
    }

    @Override
    public boolean hasWon() {
        return !positions.isEmpty() && positions.values().stream().allMatch(Boolean::booleanValue);
    }

    @Override
    public Map<Integer, Boolean> getPositionsState() {
        return Collections.unmodifiableMap(positions);
    }
}