package com.nayan.craft;

import java.util.regex.Pattern;

public class StringCalculator {

    private static final String DEFAULT_DELIMITERS = "[,\n]";

    public int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (String token : tokenize(numbers)) {
            sum += Integer.parseInt(token);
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
