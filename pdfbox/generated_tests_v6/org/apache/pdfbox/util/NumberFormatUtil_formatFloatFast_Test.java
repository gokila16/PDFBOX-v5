package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class NumberFormatUtil_formatFloatFast_Test {

    @Test
    public void testFormatFloatFastHappyPath() throws Exception {
        float value = 123.45678f;
        int maxFractionDigits = 3;
        byte[] asciiBuffer = new byte[20];
        int byteCount = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(8, byteCount);
        Assertions.assertArrayEquals("123.457".getBytes(), asciiBuffer);
    }

    @Test
    public void testFormatFloatFastEdgeCase() throws Exception {
        float value = Float.MAX_VALUE;
        int maxFractionDigits = 3;
        byte[] asciiBuffer = new byte[20];
        int byteCount = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, byteCount);
    }

    @Test
    public void testFormatFloatFastException() throws Exception {
        float value = Float.NaN;
        int maxFractionDigits = 3;
        byte[] asciiBuffer = new byte[20];
        int byteCount = NumberFormatUtil.formatFloatFast(value, maxFractionDigits, asciiBuffer);
        Assertions.assertEquals(-1, byteCount);
    }
}