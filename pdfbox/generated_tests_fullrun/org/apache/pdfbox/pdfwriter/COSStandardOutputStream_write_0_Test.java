package org.apache.pdfbox.pdfwriter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

class COSStandardOutputStream_write_0_Test {

    // Assuming COSStandardOutputStream is defined elsewhere, e.g.:
    // public class COSStandardOutputStream extends FilterOutputStream {
    //     public COSStandardOutputStream(OutputStream out) {
    //         super(out);
    //     }
    //     @Override
    //     public void write(byte[] b, int off, int len) throws IOException {
    //         super.write(b, off, len); // This will throw NPE if super.out is null
    //     }
    // }

    @Test
    void writeThrowsNullPointerExceptionWhenOutputStreamIsNull() throws Exception {
        // Setup:
        byte[] b = new byte[0];
        int off = 0;
        int len = 0;
        COSStandardOutputStream instance = new COSStandardOutputStream((OutputStream) null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(b, off, len));
    }
}