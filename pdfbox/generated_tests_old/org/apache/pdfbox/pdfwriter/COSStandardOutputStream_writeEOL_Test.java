package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSStandardOutputStream_writeEOL_Test {

    private COSStandardOutputStream cosStandardOutputStream;
    private ByteArrayOutputStream byteArrayOutputStream;

    @BeforeEach
    void setUp() {
        byteArrayOutputStream = new ByteArrayOutputStream();
        cosStandardOutputStream = new COSStandardOutputStream(byteArrayOutputStream);
    }

    @Test
    void testWriteEOL_WhenNotOnNewLine_ShouldWriteEOL() throws IOException {
        // Arrange: Ensure we are not on a new line
        cosStandardOutputStream.setOnNewLine(false);

        // Act: Call the method under test
        cosStandardOutputStream.writeEOL();

        // Assert: Verify that EOL was written to the output stream
        String expectedOutput = System.lineSeparator(); // Get the system's EOL
        String actualOutput = byteArrayOutputStream.toString();

        // Clear the output stream for the next test
        byteArrayOutputStream.reset();

        // Compare the expected and actual outputs
        assertEquals(expectedOutput, actualOutput, "The EOL should be written to the output stream.");
    }

    @Test
    void testWriteEOL_WhenAlreadyOnNewLine_ShouldNotWriteEOL() throws IOException {
        // Arrange: Ensure we are on a new line
        cosStandardOutputStream.setOnNewLine(true);

        // Act: Call the method under test
        cosStandardOutputStream.writeEOL();

        // Assert: Verify that nothing was written to the output stream
        String actualOutput = byteArrayOutputStream.toString();
        assertEquals("", actualOutput, "No output should be written when already on a new line.");
    }
}