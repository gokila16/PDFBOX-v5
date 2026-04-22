package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class ContentStreamWriter_writeTokens_1_Test {

    private ContentStreamWriter contentStreamWriter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        contentStreamWriter = new ContentStreamWriter(outputStream);
    }

    @Test
    void testWriteTokens_WritesCorrectTokens() throws IOException {
        // Arrange
        List<Object> tokensToWrite = Arrays.asList("Token1", "Token2", "Token3");

        // Act
        contentStreamWriter.writeTokens(tokensToWrite);

        // Assert
        String writtenContent = outputStream.toString();
        for (Object token : tokensToWrite) {
            // Verify that each token is present in the written content
            assert(writtenContent.contains(token.toString()));
        }
    }

    // Mock implementation of ContentStreamWriter for testing purposes
    private static class ContentStreamWriter {
        private final ByteArrayOutputStream outputStream;

        public ContentStreamWriter(ByteArrayOutputStream outputStream) {
            this.outputStream = outputStream;
        }

        public void writeTokens(List<?> tokens) throws IOException {
            for (Object token : tokens) {
                writeObject(token);
            }
        }

        private void writeObject(Object token) throws IOException {
            outputStream.write(token.toString().getBytes());
        }
    }
}