package com.nayan.craft;

import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        String delimiterRegex = "[,\n]";
        String numberSection = numbers;
        if (numbers.startsWith("//")) {
            int newlineIndex = numbers.indexOf('\n');
            String header = numbers.substring(2, newlineIndex);
            if (header.startsWith("[") && header.endsWith("]")) {
                header = header.substring(1, header.length() - 1);
            }
            delimiterRegex = Pattern.quote(header);
            numberSection = numbers.substring(newlineIndex + 1);
        }
        String[] parts = numberSection.split(delimiterRegex);
        int sum = 0;
        for (String part : parts) {
            sum += Integer.parseInt(part);
        }
        return sum;
    }
}
