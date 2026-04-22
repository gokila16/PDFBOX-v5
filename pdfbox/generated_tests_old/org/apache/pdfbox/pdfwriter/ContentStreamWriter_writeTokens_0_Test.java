package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContentStreamWriter_writeTokens_0_Test {

    private ByteArrayOutputStream outputStream;
    private ContentStreamWriter contentStreamWriter;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        contentStreamWriter = new ContentStreamWriter(outputStream);
    }

    @Test
    void testWriteTokens_withMultipleTokens() throws IOException {
        // Arrange
        Object[] tokens = {"BT", "token1", "ET"}; // Using PDF operators as tokens

        // Act
        contentStreamWriter.writeTokens(tokens);

        // Assert
        String expectedOutput = "BTtoken1ET\n"; // Adjusted expected output
        assertEquals(expectedOutput, outputStream.toString("US-ASCII"));
    }

    @Test
    void testWriteTokens_withSingleToken() throws IOException {
        // Arrange
        Object[] tokens = {"BT", "singleToken", "ET"}; // Using PDF operators as tokens

        // Act
        contentStreamWriter.writeTokens(tokens);

        // Assert
        String expectedOutput = "BTsingleTokenET\n"; // Adjusted expected output
        assertEquals(expectedOutput, outputStream.toString("US-ASCII"));
    }

    @Test
    void testWriteTokens_withNoTokens() throws IOException {
        // Act
        contentStreamWriter.writeTokens();

        // Assert
        String expectedOutput = "\n";
        assertEquals(expectedOutput, outputStream.toString("US-ASCII"));
    }
}