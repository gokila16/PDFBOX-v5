package org.apache.pdfbox.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.util.Hex; // Added import for Hex class

public class Hex_writeHexBytes_Test {

    @Test
    public void writeHexBytes_happyPath_validInput() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] inputBytes = new byte[]{0x0A, 0x1B, 0x2C}; // Example byte array
        Hex.writeHexBytes(inputBytes, outputStream);
        Assertions.assertEquals("0A1B2C", outputStream.toString("UTF-8"));
    }

    @Test
    public void writeHexBytes_emptyArray() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] inputBytes = new byte[]{}; // Empty byte array
        Hex.writeHexBytes(inputBytes, outputStream);
        Assertions.assertEquals("", outputStream.toString("UTF-8"));
    }

    @Test
    public void writeHexBytes_nullInput() throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Assertions.assertThrows(NullPointerException.class, () -> Hex.writeHexBytes(null, outputStream));
    }
}