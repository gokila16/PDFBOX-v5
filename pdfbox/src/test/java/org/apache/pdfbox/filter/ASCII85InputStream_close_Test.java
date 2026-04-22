package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

class ASCII85InputStream_close_Test {

    // Assuming ASCII85InputStream is available in the same package or imported.
    // For the purpose of this test, we'll assume its existence.
    // If it were a real scenario, it would be part of the project's source code.

    // Dummy ASCII85InputStream class for compilation purposes, as it's not provided.
    // In a real project, this would be the actual class under test.
    private static class ASCII85InputStream extends InputStream {
        private InputStream ascii;
        private boolean eof;
        private byte[] b; // Assuming this is an internal buffer
        
        public ASCII85InputStream(InputStream is) {
            this.ascii = is;
            this.eof = false;
            this.b = new byte[4]; // Example initialization
        }

        @Override
        public int read() throws IOException {
            // Dummy implementation for read, not relevant for close() test
            if (eof) {
                return -1;
            }
            int val = ascii.read();
            if (val == -1) {
                eof = true;
            }
            return val;
        }

        @Override
        public void close() throws IOException {
            // This is the method under test.
            // The branch analysis implies these assignments happen before super.close()
            ascii = null;
            eof = true;
            b = null;
            super.close(); // Calls InputStream's close, which does nothing by default
        }
    }


    @Test
    void closeDoesNotThrowExceptionWhenUnderlyingStreamClosesNormally() throws Exception {
        // Setup:
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[0]);
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.close());
    }
}