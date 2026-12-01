package katas.stringcalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringCalculator {

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        String delimiterRegex = ",|\n";
        String body = numbers;

        if (numbers.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.+)\n(.*)", Pattern.DOTALL).matcher(numbers);
            if (matcher.matches()) {
                String customDelimiter = matcher.group(1);
                body = matcher.group(2);
                if (customDelimiter.startsWith("[") && customDelimiter.endsWith("]")) {
                    customDelimiter = customDelimiter.substring(1, customDelimiter.length() - 1);
                }
                delimiterRegex = Pattern.quote(customDelimiter) + "|\n";
            }
        }

        String[] tokens = body.split(delimiterRegex);
        List<Integer> negatives = new ArrayList<>();
        int sum = 0;

        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            int value = Integer.parseInt(token.trim());
            if (value < 0) {
                negatives.add(value);
            } else if (value <= 1000) {
                sum += value;
            }
        }

        if (!negatives.isEmpty()) {
            String msg = negatives.stream().map(String::valueOf).collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Números negativos não são permitidos: " + msg);
        }

        return sum;
    }
}