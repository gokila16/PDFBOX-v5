package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

public class COSBoolean_writePDF_Test {

    @Test
    void writePDF_trueValue_writesTrueBytes() throws IOException {
        // Setup:
        COSBoolean cosBoolean = COSBoolean.TRUE;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] expectedBytes = new byte[] { 't', 'r', 'u', 'e' };

        // Method calls:
        cosBoolean.writePDF(outputStream);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, outputStream.toByteArray());
    }

    @Test
    void writePDF_falseValue_writesFalseBytes() throws IOException {
        // Setup:
        COSBoolean cosBoolean = COSBoolean.FALSE;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] expectedBytes = new byte[] { 'f', 'a', 'l', 's', 'e' };

        // Method calls:
        cosBoolean.writePDF(outputStream);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, outputStream.toByteArray());
    }

    @Test
    void writePDF_outputStreamThrowsIOException_propagatesException() throws Exception {
        // Setup:
        COSBoolean cosBooleanTrue = COSBoolean.TRUE;
        COSBoolean cosBooleanFalse = COSBoolean.FALSE;
        OutputStream faultyOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Test IOException from write(int)");
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                throw new IOException("Test IOException from write(byte[], int, int)");
            }
        };

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> cosBooleanTrue.writePDF(faultyOutputStream));
        Assertions.assertThrows(IOException.class, () -> cosBooleanFalse.writePDF(faultyOutputStream));
    }
}