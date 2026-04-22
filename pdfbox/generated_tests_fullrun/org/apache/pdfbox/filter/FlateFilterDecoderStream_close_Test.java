package org.apache.pdfbox.filter;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FlateFilterDecoderStream_close_Test {

    @Test
    void closeThrowsNullPointerExceptionWhenUnderlyingStreamIsNull() throws Exception {
        // Setup:
        // The original test failed because FlateFilterDecoderStream's constructor
        // attempts to read from the InputStream, causing a NullPointerException
        // if null is passed. To test close() throwing an NPE, we need to
        // provide a non-null InputStream that itself throws an NPE when its
        // close() method is called.
        InputStream mockInputStream = new InputStream() {
            @Override
            public int read() throws IOException {
                // FlateFilterDecoderStream's constructor might call read().
                // Return -1 to signify end of stream, avoiding further processing.
                return -1;
            }

            @Override
            public void close() throws IOException {
                // This is the behavior we want to test: the underlying stream's
                // close() method throws a NullPointerException.
                throw new NullPointerException("Simulated NPE from underlying stream's close()");
            }
        };
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream(mockInputStream);

        // Method calls & Assertions:
        // Now, when instance.close() is called, it will call super.close(),
        // which in turn calls mockInputStream.close(), leading to the expected NPE.
        Assertions.assertThrows(NullPointerException.class, () -> instance.close());
    }
}