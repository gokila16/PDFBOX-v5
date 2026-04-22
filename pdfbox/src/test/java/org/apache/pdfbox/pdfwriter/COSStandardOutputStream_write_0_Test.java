package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class COSStandardOutputStream_write_0_Test {

    // Assuming COSStandardOutputStream is a class defined in org.apache.pdfbox.pdfwriter
    // and has a constructor that takes an OutputStream, e.g., COSStandardOutputStream(OutputStream out)
    // and overrides the write(byte[] b, int off, int len) method.

    @Test
    public void writeThrowsNullPointerExceptionWhenOutputStreamIsNull() throws IOException {
        // Setup
        OutputStream outputStream = (OutputStream) null;
        COSStandardOutputStream instance = new COSStandardOutputStream(outputStream);
        byte[] b = new byte[0];
        int off = 0;
        int len = 0;

        // Method calls and Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(b, off, len));
    }
}