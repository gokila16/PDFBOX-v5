package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSStandardOutputStream_write_1_Test {

    private COSStandardOutputStream cosStandardOutputStream;
    private ByteArrayOutputStream byteArrayOutputStream;

    @BeforeEach
    void setUp() {
        byteArrayOutputStream = new ByteArrayOutputStream();
        cosStandardOutputStream = new COSStandardOutputStream(byteArrayOutputStream);
    }

    @Test
    void testWriteSingleByte() throws IOException {
        int byteToWrite = 65; // ASCII value for 'A'
        
        // Act
        cosStandardOutputStream.write(byteToWrite);
        
        // Assert
        byte[] writtenBytes = byteArrayOutputStream.toByteArray();
        assertEquals(1, writtenBytes.length, "The number of bytes written should be 1.");
        assertEquals(byteToWrite, writtenBytes[0], "The written byte should match the input byte.");
    }
}