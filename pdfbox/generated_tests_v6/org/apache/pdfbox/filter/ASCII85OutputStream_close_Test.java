package org.apache.pdfbox.filter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ASCII85OutputStream_close_Test {

    @Test
    void closeHappyPath() throws Exception {
        FilterOutputStream receiver = new FilterOutputStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // Simulate writing to the stream
            }
        });
        Assertions.assertDoesNotThrow(() -> receiver.close());
    }

    @Test
    void closeThrowsIOException() throws Exception {
        FilterOutputStream receiver = new FilterOutputStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // Simulate writing to the stream
            }
            @Override
            public void close() throws IOException {
                throw new IOException("Error closing stream");
            }
        });
        Assertions.assertThrows(IOException.class, () -> receiver.close());
    }

    @Test
    void closeNullStream() throws Exception {
        FilterOutputStream receiver = new FilterOutputStream((OutputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> receiver.close());
    }
}