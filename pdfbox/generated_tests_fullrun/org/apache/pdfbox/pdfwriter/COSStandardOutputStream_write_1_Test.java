package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class COSStandardOutputStream_write_1_Test {

    // Assuming COSStandardOutputStream is a class that extends FilterOutputStream
    // and has a constructor COSStandardOutputStream(OutputStream out)
    // and its write(int b) method calls super.write(b) or directly out.write(b).
    // We cannot define the production class here, so we just use its type.

    @Test
    void writeSuccessfullyWritesByte() throws IOException {
        // Setup:
        ByteArrayOutputStream underlyingStream = new ByteArrayOutputStream();
        COSStandardOutputStream instance = new COSStandardOutputStream(underlyingStream);
        int b = 65;

        // Method calls:
        instance.write(b);

        // Assertions:
        Assertions.assertEquals(1, underlyingStream.size());
        Assertions.assertEquals(b, underlyingStream.toByteArray()[0]);
    }

    @Test
    void writeThrowsIOExceptionWhenUnderlyingStreamFails() throws Exception {
        // Setup:
        OutputStream throwingOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
        };
        COSStandardOutputStream instance = new COSStandardOutputStream(throwingOutputStream);
        int b = 0;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.write(b));
        // Assertions:
        // The assertThrows call itself verifies the exception.
    }
}