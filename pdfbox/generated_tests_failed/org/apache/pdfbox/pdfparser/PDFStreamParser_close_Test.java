package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.cos.COSBase; // Added import
import org.apache.pdfbox.cos.COSStream; // Added import
import org.apache.pdfbox.pdmodel.PDResources; // Added import
import java.io.InputStream; // Added import

public class PDFStreamParser_close_Test {

    @Test
    void close_sourceNotNullAndNotClosed_completesSuccessfully() throws Exception {
        // Setup:
        RandomAccessReadBuffer realSource = new RandomAccessReadBuffer(new byte[0]);
        
        // Create a PDContentStream stub that returns our realSource
        PDContentStream pdContentstream = new PDContentStream() {
            @Override
            public RandomAccessReadBuffer getContentsForStreamParsing() throws IOException {
                return realSource;
            }
            @Override
            public COSBase getCOSObject() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public COSStream getStream() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public PDResources getResources() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public InputStream getContents() throws IOException { throw new UnsupportedOperationException("Not implemented for test"); }
        };

        PDFStreamParser parser = new PDFStreamParser(pdContentstream);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> parser.close());

        // Assertions:
        Assertions.assertTrue(realSource.isClosed(), "The RandomAccessReadBuffer source should be closed after parser.close()");
    }

    @Test
    void close_sourceNotNullAndNotClosed_sourceCloseThrowsIOException_rethrows() throws IOException {
        // Setup:
        RandomAccessReadBuffer realSource = new RandomAccessReadBuffer(new byte[0]) {
            @Override
            public void close() throws IOException {
                super.close(); // Ensure internal state is updated if needed
                throw new IOException("Simulated IOException during RandomAccessReadBuffer close()");
            }
        };
        
        // Create a PDContentStream stub that returns our realSource
        PDContentStream pdContentstream = new PDContentStream() {
            @Override
            public RandomAccessReadBuffer getContentsForStreamParsing() throws IOException {
                return realSource;
            }
            @Override
            public COSBase getCOSObject() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public COSStream getStream() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public PDResources getResources() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public InputStream getContents() throws IOException { throw new UnsupportedOperationException("Not implemented for test"); }
        };

        PDFStreamParser parser = new PDFStreamParser(pdContentstream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> parser.close());
    }

    @Test
    void close_sourceIsNull_doesNothing() throws Exception {
        // Setup:
        // Create a PDContentStream stub that returns null for getContentsForStreamParsing()
        PDContentStream pdContentstream = new PDContentStream() {
            @Override
            public RandomAccessReadBuffer getContentsForStreamParsing() throws IOException {
                return null; // This will make parser.source null
            }
            @Override
            public COSBase getCOSObject() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public COSStream getStream() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public PDResources getResources() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public InputStream getContents() throws IOException { throw new UnsupportedOperationException("Not implemented for test"); }
        };

        PDFStreamParser parser = new PDFStreamParser(pdContentstream);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> parser.close());
    }

    @Test
    void close_sourceIsNotNullAndAlreadyClosed_doesNothing() throws Exception {
        // Setup:
        RandomAccessReadBuffer realSource = new RandomAccessReadBuffer(new byte[0]);
        Assertions.assertFalse(realSource.isClosed(), "Source should initially not be closed");
        realSource.close(); // Pre-close the source
        Assertions.assertTrue(realSource.isClosed(), "Source should be closed after pre-closing");

        // Create a PDContentStream stub that returns our realSource
        PDContentStream pdContentstream = new PDContentStream() {
            @Override
            public RandomAccessReadBuffer getContentsForStreamParsing() throws IOException {
                return realSource;
            }
            @Override
            public COSBase getCOSObject() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public COSStream getStream() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public PDResources getResources() { throw new UnsupportedOperationException("Not implemented for test"); }
            @Override
            public InputStream getContents() throws IOException { throw new UnsupportedOperationException("Not implemented for test"); }
        };

        PDFStreamParser parser = new PDFStreamParser(pdContentstream);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> parser.close());

        // Assertions:
        Assertions.assertTrue(realSource.isClosed(), "Source should remain closed after parser.close() when already closed");
    }
}