package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_getChars_Test {

    @Test
    public void testGetCharsHappyPath() throws Exception {
        char[] result = Hex.getChars((short) 255);
        Assertions.assertArrayEquals(new char[] {'F', 'F', 'F', 'F'}, result);
    }

    @Test
    public void testGetCharsEdgeCase() throws Exception {
        char[] result = Hex.getChars((short) 0);
        Assertions.assertArrayEquals(new char[] {'0', '0', '0', '0'}, result);
    }

    @Test
    public void testGetCharsNegativeValue() throws Exception {
        char[] result = Hex.getChars((short) -1);
        Assertions.assertArrayEquals(new char[] {'F', 'F', 'F', 'F'}, result);
    }
}