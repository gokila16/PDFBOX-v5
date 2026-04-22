package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class COSBoolean_writePDF_Test {

    private static final byte[] TRUE_BYTES = "true".getBytes(); // Assuming TRUE_BYTES is "true"
    private static final byte[] FALSE_BYTES = "false".getBytes(); // Assuming FALSE_BYTES is "false"

    @Test
    void testWritePDF_WhenValueIsTrue_ShouldWriteTrueBytes() throws IOException {
        // Arrange
        COSBoolean cosBooleanTrue = COSBoolean.TRUE; // Assuming there's a public static TRUE constant
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        cosBooleanTrue.writePDF(outputStream);

        // Assert
        assertArrayEquals(TRUE_BYTES, outputStream.toByteArray(), "The output should match TRUE_BYTES when value is true.");
    }

    @Test
    void testWritePDF_WhenValueIsFalse_ShouldWriteFalseBytes() throws IOException {
        // Arrange
        COSBoolean cosBooleanFalse = COSBoolean.FALSE; // Assuming there's a public static FALSE constant
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        cosBooleanFalse.writePDF(outputStream);

        // Assert
        assertArrayEquals(FALSE_BYTES, outputStream.toByteArray(), "The output should match FALSE_BYTES when value is false.");
    }
}