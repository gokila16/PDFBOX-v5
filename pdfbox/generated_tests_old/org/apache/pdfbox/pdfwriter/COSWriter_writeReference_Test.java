package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSWriter_writeReference_Test {

    private COSWriter cosWriter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        cosWriter = new COSWriter(outputStream);
    }

    @Test
    void testWriteReference() throws IOException {
        // Arrange
        COSBase mockCOSBase = Mockito.mock(COSBase.class);
        // Mock the behavior of the COSBase object to return a specific object key
        COSObjectKey objectKey = new COSObjectKey(1, 0); // Example object key
        Mockito.when(mockCOSBase.getObjectKey()).thenReturn(objectKey);

        // Act
        cosWriter.writeReference(mockCOSBase);

        // Assert
        String actualOutput = outputStream.toString(StandardCharsets.ISO_8859_1.name());
        assertEquals("1 0 R\n", actualOutput, "The output should match the expected format.");
    }
}