package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSFilterInputStream_read_1_Test {

    @Test
    void readReturnsNegativeOneOnEOF() throws IOException {
        COSFilterInputStream instance = new COSFilterInputStream((InputStream) null, new int[0]);
        int bytesRead = instance.read(new byte[0], 0, 0);
        Assertions.assertEquals(-1, bytesRead);
    }

    @Test
    void readReturnsZeroWhenLengthIsZero() throws IOException {
        COSFilterInputStream instance = new COSFilterInputStream((InputStream) null, new int[0]);
        int bytesRead = instance.read(new byte[0], 0, 0);
        Assertions.assertEquals(0, bytesRead);
    }

    @Test
    void readThrowsIOExceptionOnInvalidInputStream() throws IOException {
        COSFilterInputStream instance = new COSFilterInputStream((InputStream) null, new int[0]);
        Assertions.assertThrows(IOException.class, () -> instance.read(new byte[0], 0, 0));
    }
}