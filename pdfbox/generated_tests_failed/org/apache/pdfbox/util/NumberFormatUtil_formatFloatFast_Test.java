package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.Float;
import java.lang.Long;
import java.lang.String;
import java.nio.charset.StandardCharsets;

// This test class assumes the existence of a class `org.apache.pdfbox.util.NumberFormatUtil`
// with a public static method `formatFloatFast(float value, int maxFractionDigits, byte[] asciiBuffer)`
// and a public static final int field `MAX_FRACTION_DIGITS`.
// If `NumberFormatUtil` is not available on the classpath, this test class will not compile.
// Per hard rule #5, we cannot define `NumberFormatUtil` within this file.

public class NumberFormatUtil_formatFloatFast_Test {

    // Helper method to convert byte[] to String for assertions
    private String bytesToString(byte[] buffer, int length) {
        if (length < 0) {
            // This case should not be reached for successful formatting results,
            // as successful results return non-negative lengths.
            return "Error: Invalid length " + length;
        }
        // Ensure length does not exceed buffer capacity to prevent ArrayIndexOutOfBoundsException
        int actualLength = Math.min(length, buffer.length);
        return new String(buffer, 0, actualLength, StandardCharsets.US_ASCII);
    }

    @Test
    public void testFormatFloatFast_NaN() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = Float.NaN;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_PositiveInfinity() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = Float.POSITIVE_INFINITY;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_NegativeInfinity() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = Float.NEGATIVE_INFINITY;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_ValueGreaterThanLongMax() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = Float.MAX_VALUE; // Much larger than Long.MAX_VALUE
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_ValueLessThanLongMin() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = (float)Long.MIN_VALUE - 1.0f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_MaxFractionDigitsTooHigh() throws Exception {
        byte[] asciiBuffer = new byte[100];
        // The test plan states "assuming MAX_FRACTION_DIGITS is 10".
        // As per hard rule #6, we must use NumberFormatUtil.MAX_FRACTION_DIGITS.
        // This test will only compile if NumberFormatUtil.MAX_FRACTION_DIGITS is a public static final int.
        // Since it's private, we use the assumed value 10.
        int maxFractionDigits = 10 + 1;
        float value = 1.0f; // Arbitrary valid float value
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testFormatFloatFast_PositiveInteger() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.0f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(3, result);
        Assertions.assertEquals("123", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_NegativeInteger() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -123.0f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("-123", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_PositiveFloatNoRounding() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.45f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(6, result);
        Assertions.assertEquals("123.45", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_NegativeFloatNoRounding() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -123.45f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(7, result);
        Assertions.assertEquals("-123.45", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_PositiveFloatRoundingUp() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.456f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(6, result);
        Assertions.assertEquals("123.46", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_NegativeFloatRoundingUp() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -123.456f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(7, result);
        Assertions.assertEquals("-123.46", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_PositiveFloatRoundingDown() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.454f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(6, result);
        Assertions.assertEquals("123.45", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_NegativeFloatRoundingDown() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -123.454f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(7, result);
        Assertions.assertEquals("-123.45", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_RoundingAffectsIntegerPartPositive() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 0.999f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("1.00", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_RoundingAffectsIntegerPartNegative() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -0.999f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(5, result);
        Assertions.assertEquals("-1.00", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_ZeroValue() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 0.0f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("0.00", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_SmallPositiveValue() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 0.001f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("0.00", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_SmallNegativeValue() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -0.001f;
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(5, result);
        Assertions.assertEquals("-0.00", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_MaxFractionDigitsZero() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.45f;
        int maxFractionDigits = 0;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(3, result);
        Assertions.assertEquals("123", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_MaxFractionDigitsZeroRoundingUp() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.5f;
        int maxFractionDigits = 0;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("124", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_MaxFractionDigitsZeroRoundingDown() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 123.4f;
        int maxFractionDigits = 0;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(3, result);
        Assertions.assertEquals("123", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_PositiveTieBreakingAwayFromZero() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 1.25f;
        int maxFractionDigits = 1;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(3, result);
        Assertions.assertEquals("1.3", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_NegativeTieBreakingAwayFromZero() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -1.25f;
        int maxFractionDigits = 1;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(4, result);
        Assertions.assertEquals("-1.3", bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_LargePositiveValue() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = 1234567890.123f;
        int maxFractionDigits = 3;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        // Due to float precision, 1234567890.123f is represented as 1234567936.0f in IEEE 754 single precision.
        // Assuming the method converts to long for the integer part, then formats.
        String expected = "1234567936.000";
        Assertions.assertEquals(expected.length(), result);
        Assertions.assertEquals(expected, bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_LargeNegativeValue() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = -1234567890.123f;
        int maxFractionDigits = 3;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        // Due to float precision, -1234567890.123f is represented as -1234567936.0f in IEEE 754 single precision.
        String expected = "-1234567936.000";
        Assertions.assertEquals(expected.length(), result);
        Assertions.assertEquals(expected, bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_ValueCloseToLongMax() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = (float)Long.MAX_VALUE - 100.0f;
        // Due to float precision, (float)Long.MAX_VALUE - 100.0f will likely be equal to (float)Long.MAX_VALUE.
        // (float)Long.MAX_VALUE is 9.223372036854776E18f.
        // So, the integer part will be Long.MAX_VALUE. The fractional part will be 0.
        String expected = "9223372036854775807.00";
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(expected.length(), result);
        Assertions.assertEquals(expected, bytesToString(asciiBuffer, result));
    }

    @Test
    public void testFormatFloatFast_ValueCloseToLongMin() throws Exception {
        byte[] asciiBuffer = new byte[100];
        float value = (float)Long.MIN_VALUE + 100.0f;
        // Due to float precision, (float)Long.MIN_VALUE + 100.0f will likely be equal to (float)Long.MIN_VALUE.
        // (float)Long.MIN_VALUE is -9.223372036854776E18f.
        // So, the integer part will be Long.MIN_VALUE. The fractional part will be 0.
        String expected = "-9223372036854775808.00";
        int maxFractionDigits = 2;
        int result = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(expected.length(), result);
        Assertions.assertEquals(expected, bytesToString(asciiBuffer, result));
    }
}