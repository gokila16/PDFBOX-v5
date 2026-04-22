package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Hex_getString_Test {

    @Test
    public void getStringWithNullByteArray() throws Exception {
        assertThrows(NullPointerException.class, () -> Hex.getString((byte[]) null));
    }

    @Test
    public void getStringWithEmptyByteArray() throws Exception {
        assertEquals("", Hex.getString(new byte[]{}));
    }

    @Test
    public void getStringWithSingleZeroByte() throws Exception {
        assertEquals("00", Hex.getString(new byte[]{0x00}));
    }

    @Test
    public void getStringWithSingleMaxByte() throws Exception {
        assertEquals("FF", Hex.getString(new byte[]{(byte) 0xFF}));
    }

    @Test
    public void getStringWithMultipleBytes() throws Exception {
        assertEquals("010ACDEF", Hex.getString(new byte[]{0x01, 0x0A, (byte) 0xCD, (byte) 0xEF}));
    }
}