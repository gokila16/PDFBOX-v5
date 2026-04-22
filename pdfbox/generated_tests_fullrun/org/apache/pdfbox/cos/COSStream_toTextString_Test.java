package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream; // Added this import for createOutputStream()
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSStream;
// Removed org.apache.pdfbox.io.RandomAccessReadBuffer as it's no longer used for constructor

public class COSStream_toTextString_Test {

    @Test
    public void toTextString_happyPath_simpleContent() throws Exception {
        byte[] contentBytes = "Hello World".getBytes(StandardCharsets.UTF_8);
        // Use default constructor and createOutputStream() to set content
        COSStream cosStream = new COSStream();
        try (OutputStream os = cosStream.createOutputStream()) {
            os.write(contentBytes);
        }
        String result = cosStream.toTextString();
        assertEquals("Hello World", result);
    }

    @Test
    public void toTextString_happyPath_emptyContent() throws Exception {
        byte[] contentBytes = new byte[0];
        // Use default constructor and createOutputStream() to set content
        COSStream cosStream = new COSStream();
        try (OutputStream os = cosStream.createOutputStream()) {
            os.write(contentBytes);
        }
        String result = cosStream.toTextString();
        assertEquals("", result);
    }

    // The original test toTextString_exceptionPath_ioExceptionDuringRead cannot be fixed
    // under the given constraints because there is no allowed way to construct COSStream
    // with an InputStream that throws an IOException during read, if COSStream(RandomAccessRead)
    // is unavailable and RandomAccessBuffer is disallowed.
    // As per constraints, if a test cannot be written, it must be omitted.
}