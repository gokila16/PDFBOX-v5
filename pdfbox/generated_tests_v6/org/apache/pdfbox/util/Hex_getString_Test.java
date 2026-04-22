package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Hex_getString_Test {

    @Test
    public void testGetStringHappyPath() throws Exception {
        byte[] inputBytes = new byte[]{0x0F, 0x1A, 0x2B, 0x3C};
        String result = Hex.getString(inputBytes);
        assertEquals("0F1A2B3C", result);
    }

    @Test
    public void testGetStringEmptyArray() throws Exception {
        byte[] inputBytes = new byte[]{};
        String result = Hex.getString(inputBytes);
        assertEquals("", result);
    }

    @Test
    public void testGetStringNullInput() throws Exception {
        assertThrows(NullPointerException.class, () -> Hex.getString((byte[]) null));
    }
}