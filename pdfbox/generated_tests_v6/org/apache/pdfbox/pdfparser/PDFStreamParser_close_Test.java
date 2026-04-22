package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.io.RandomAccessReadBuffer;

public class PDFStreamParser_close_Test {

    @Test
    public void closeResourceSuccessfully() throws IOException {
        RandomAccessReadBuffer source = new RandomAccessReadBuffer((ByteArrayOutputStream) null);
        source.close();
        Assertions.assertTrue(source.isClosed());
    }

    @Test
    public void closeResourceWhenAlreadyClosed() throws IOException {
        RandomAccessReadBuffer source = new RandomAccessReadBuffer((ByteArrayOutputStream) null);
        source.close();
        Assertions.assertDoesNotThrow(() -> source.close());
    }

    @Test
    public void closeResourceThrowsIOException() throws IOException {
        RandomAccessReadBuffer source = new RandomAccessReadBuffer((ByteArrayOutputStream) null); // TODO: Simulate an error condition
        Assertions.assertThrows(IOException.class, () -> source.close()); // TODO: Ensure this call simulates an IOException
    }
}