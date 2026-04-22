package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Hex_getBytes_Test {

    @Test
    public void happyPathTest() throws Exception {
        byte[] inputBytes = new byte[]{0x0A, 0x1B, 0x2C};
        byte[] asciiBytes = Hex.getBytes(inputBytes);
        assertArrayEquals(new byte[]{'0', 'A', '1', 'B', '2', 'C'}, asciiBytes);
    }

    @Test
    public void edgeCaseEmptyArrayTest() throws Exception {
        byte[] inputBytes = new byte[]{};
        byte[] asciiBytes = Hex.getBytes(inputBytes);
        assertArrayEquals(new byte[]{}, asciiBytes);
    }

    @Test
    public void nullInputTest() throws Exception {
        assertThrows(NullPointerException.class, () -> Hex.getBytes((byte[]) null));
    }
}