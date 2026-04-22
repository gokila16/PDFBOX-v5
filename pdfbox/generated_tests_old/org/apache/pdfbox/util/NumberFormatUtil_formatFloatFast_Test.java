package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberFormatUtil_formatFloatFast_Test {

    private static final int MAX_FRACTION_DIGITS = 6; // Assuming a constant for max fraction digits
    private static final int BUFFER_SIZE = 20; // Size of the ASCII buffer

    @Test
    public void testFormatFloatFast_ValidInput() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = 123.45678f;
        int maxFractionDigits = 4;

        int bytesUsed = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        String formattedValue = new String(asciiBuffer, 0, bytesUsed);
        assertEquals("123.4568", formattedValue, "The formatted value should match the expected output.");
    }

    @Test
    public void testFormatFloatFast_NegativeValue() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = -987.65432f;
        int maxFractionDigits = 3;

        int bytesUsed = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        String formattedValue = new String(asciiBuffer, 0, bytesUsed);
        assertEquals("-987.654", formattedValue, "The formatted value should match the expected output for negative values.");
    }

    @Test
    public void testFormatFloatFast_TooManyFractionDigits() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = 1.23456789f;
        int maxFractionDigits = 10; // Exceeds the assumed MAX_FRACTION_DIGITS

        int result = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        assertEquals(-1, result, "The method should return -1 for too many fraction digits.");
    }

    @Test
    public void testFormatFloatFast_NaNValue() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = Float.NaN;
        int maxFractionDigits = 2;

        int result = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        assertEquals(-1, result, "The method should return -1 for NaN values.");
    }

    @Test
    public void testFormatFloatFast_InfiniteValue() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = Float.POSITIVE_INFINITY;
        int maxFractionDigits = 2;

        int result = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        assertEquals(-1, result, "The method should return -1 for infinite values.");
    }

    @Test
    public void testFormatFloatFast_ExceedsLongMaxValue() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = Float.MAX_VALUE; // Use Float.MAX_VALUE to represent a very large float
        int maxFractionDigits = 2;

        int result = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        assertEquals(-1, result, "The method should return -1 for values greater than Long.MAX_VALUE.");
    }

    @Test
    public void testFormatFloatFast_BelowLongMinValue() {
        byte[] asciiBuffer = new byte[BUFFER_SIZE];
        float inputValue = Long.MIN_VALUE - 1.0f; // Below Long.MIN_VALUE
        int maxFractionDigits = 2;

        int result = NumberFormatUtil.formatFloatFast(inputValue, maxFractionDigits, asciiBuffer);

        assertEquals(-1, result, "The method should return -1 for values less than or equal to Long.MIN_VALUE.");
    }
}