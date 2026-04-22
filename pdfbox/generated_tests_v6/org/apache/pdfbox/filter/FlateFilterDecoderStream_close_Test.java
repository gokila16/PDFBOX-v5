package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FlateFilterDecoderStream_close_Test {

    @Test
    void closeHappyPath() throws Exception {
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) new byte[0]);
        Assertions.assertDoesNotThrow(() -> instance.close());
    }

    @Test
    void closeWithIOException() throws IOException {
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) new byte[0]); // TODO: Set up a scenario that causes IOException
        Assertions.assertThrows(IOException.class, () -> instance.close());
    }
}