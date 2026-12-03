package com.nayan.craft;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final String DEFAULT_DELIMITERS = "[,\n]";
    private static final int MAX_ALLOWED_NUMBER = 1000;

    public int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        List<String> negatives = new ArrayList<>();
        int sum = 0;
        for (String token : tokenize(numbers)) {
            int value = Integer.parseInt(token);
            if (value < 0) {
                negatives.add(String.valueOf(value));
            } else if (value <= MAX_ALLOWED_NUMBER) {
                sum += value;
            }
        }
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException(
                    "Negatives not allowed: " + String.join(", ", negatives));
        }
        return sum;
    }

    private String[] tokenize(String numbers) {
        if (!numbers.startsWith("//")) {
            return numbers.split(DEFAULT_DELIMITERS);
        }
        int newlineIndex = numbers.indexOf('\n');
        String delimiter = extractDelimiter(numbers.substring(2, newlineIndex));
        String numberSection = numbers.substring(newlineIndex + 1);
        return numberSection.split(delimiter);
    }

    private String extractDelimiter(String header) {
        if (header.startsWith("[") && header.endsWith("]")) {
            header = header.substring(1, header.length() - 1);
        }
        return Pattern.quote(header);
    }
}
