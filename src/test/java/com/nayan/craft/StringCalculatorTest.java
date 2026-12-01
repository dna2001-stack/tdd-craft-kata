package com.nayan.craft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StringCalculatorTest {

    private final StringCalculator calculator = new StringCalculator();

    @Test
    void returnsZeroForEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    void returnsNumberForSingleValue() {
        assertEquals(5, calculator.add("5"));
    }

    @Test
    void returnsSumForTwoCommaSeparatedNumbers() {
        assertEquals(3, calculator.add("1,2"));
    }
}
