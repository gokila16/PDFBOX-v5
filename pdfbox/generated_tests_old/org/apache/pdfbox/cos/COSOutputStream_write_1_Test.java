package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSOutputStream_write_1_Test {

    private COSOutputStream cosOutputStream;
    private ByteArrayOutputStream byteArrayOutputStream;

    @BeforeEach
    void setUp() {
        byteArrayOutputStream = new ByteArrayOutputStream();
        // Create a COSDictionary instance
        COSDictionary cosDictionary = new COSDictionary();
        
        // Create a COSOutputStream with the required parameters
        cosOutputStream = new COSOutputStream(Collections.emptyList(), cosDictionary, byteArrayOutputStream);
    }

    @Test
    void testWriteSingleByteToBuffer() throws IOException {
        // Arrange
        int byteToWrite = 65; // ASCII value for 'A'

        // Act
        cosOutputStream.write(byteToWrite);
        cosOutputStream.flush(); // Ensure all data is written out

        // Assert
        byte[] writtenBytes = byteArrayOutputStream.toByteArray();
        assertEquals(1, writtenBytes.length, "The output stream should contain exactly one byte.");
        assertEquals(byteToWrite, writtenBytes[0], "The byte written to the output stream should match the input byte.");
    }

    @Test
    void testWriteMultipleBytesToBuffer() throws IOException {
        // Arrange
        int[] bytesToWrite = {66, 67, 68}; // ASCII values for 'B', 'C', 'D'

        // Act
        for (int byteValue : bytesToWrite) {
            cosOutputStream.write(byteValue);
        }
        cosOutputStream.flush(); // Ensure all data is written out

        // Assert
        byte[] writtenBytes = byteArrayOutputStream.toByteArray();
        assertEquals(3, writtenBytes.length, "The output stream should contain exactly three bytes.");
        assertEquals(66, writtenBytes[0], "The first byte should be 'B'.");
        assertEquals(67, writtenBytes[1], "The second byte should be 'C'.");
        assertEquals(68, writtenBytes[2], "The third byte should be 'D'.");
    }
}