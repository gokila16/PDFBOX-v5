package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.Short;

public class Hex_getChars_Test {

    @Test
    public void getChars_zeroValue() throws Exception {
        char[] result = Hex.getChars((short) 0);
        Assertions.assertArrayEquals(new char[]{'0', '0', '0', '0'}, result);
    }

    @Test
    public void getChars_positiveValue() throws Exception {
        char[] result = Hex.getChars((short) 0x1234);
        Assertions.assertArrayEquals(new char[]{'1', '2', '3', '4'}, result);
    }

    @Test
    public void getChars_maxValue() throws Exception {
        char[] result = Hex.getChars(Short.MAX_VALUE);
        Assertions.assertArrayEquals(new char[]{'7', 'F', 'F', 'F'}, result);
    }

    @Test
    public void getChars_minValue() throws Exception {
        char[] result = Hex.getChars(Short.MIN_VALUE);
        Assertions.assertArrayEquals(new char[]{'8', '0', '0', '0'}, result);
    }

    @Test
    public void getChars_negativeOneValue() throws Exception {
        char[] result = Hex.getChars((short) -1);
        Assertions.assertArrayEquals(new char[]{'F', 'F', 'F', 'F'}, result);
    }

    @Test
    public void getChars_anotherNegativeValue() throws Exception {
        char[] result = Hex.getChars((short) -10);
        Assertions.assertArrayEquals(new char[]{'F', 'F', 'F', '6'}, result);
    }

    @Test
    public void getChars_mixedNibbles() throws Exception {
        char[] result = Hex.getChars((short) 0xABCD);
        Assertions.assertArrayEquals(new char[]{'A', 'B', 'C', 'D'}, result);
    }

    @Test
    public void getChars_singleNibbleValue() throws Exception {
        char[] result = Hex.getChars((short) 0x000F);
        Assertions.assertArrayEquals(new char[]{'0', '0', '0', 'F'}, result);
    }
}