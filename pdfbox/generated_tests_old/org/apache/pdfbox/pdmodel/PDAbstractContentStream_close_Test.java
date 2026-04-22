package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;

import static org.mockito.Mockito.*;

class PDAbstractContentStream_close_Test {

    private PDAbstractContentStream contentStream;
    private OutputStream mockOutputStream;
    private PDDocument mockDocument;
    private PDResources mockResources;

    // Concrete subclass for testing purposes
    private class TestContentStream extends PDAbstractContentStream {
        protected TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        public void close() throws IOException {
            super.close();
        }
    }

    @BeforeEach
    void setUp() {
        mockOutputStream = Mockito.mock(OutputStream.class);
        mockDocument = Mockito.mock(PDDocument.class);
        mockResources = Mockito.mock(PDResources.class);
        contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);
    }

    @Test
    void testClose_closesStream() throws IOException {
        // Act
        contentStream.close();

        // Assert
        verify(mockOutputStream).close();
    }
}