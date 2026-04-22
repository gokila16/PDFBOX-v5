package org.apache.pdfbox.pdfwriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters; // Ensure this import is correct
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

class COSWriter_visitFromString_Test {

    private COSWriter cosWriter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        // Create a mock for CompressParameters
        CompressParameters compressParameters = mock(CompressParameters.class);
        // Use the constructor that takes OutputStream and CompressParameters
        cosWriter = new COSWriter(outputStream, compressParameters);
    }

    @Test
    void testVisitFromString() throws IOException {
        // Arrange
        COSString testString = new COSString("Hello, PDF!");

        // Act
        cosWriter.visitFromString(testString);

        // Assert
        String output = outputStream.toString();
        assertEquals("Hello, PDF!", output, "The output should match the input string.");
    }
}