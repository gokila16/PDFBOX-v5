package org.apache.pdfbox.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_writeHexByte_Test {

    @Test
    public void writeHexByte_validByte_writesCorrectHexValues() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte inputByte = (byte) 0xAB; // Example byte
        Hex.writeHexByte(inputByte, outputStream);
        Assertions.assertArrayEquals(new byte[]{'A', 'B'}, outputStream.toByteArray());
    }

    @Test
    public void writeHexByte_nullOutputStream_throwsNullPointerException() {
        byte inputByte = (byte) 0xAB; // Example byte
        Assertions.assertThrows(NullPointerException.class, () -> Hex.writeHexByte(inputByte, null));
    }

    @Test
    public void writeHexByte_emptyByte_writesCorrectHexValues() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte inputByte = (byte) 0x00; // Example byte
        Hex.writeHexByte(inputByte, outputStream);
        Assertions.assertArrayEquals(new byte[]{'0', '0'}, outputStream.toByteArray());
    }
}