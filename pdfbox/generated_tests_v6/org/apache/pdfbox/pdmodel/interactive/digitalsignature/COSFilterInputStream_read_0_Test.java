package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.COSFilterInputStream;

class COSFilterInputStream_read_0_Test {

    @Test
    void readReturnsNegativeOneAtEOF() throws IOException {
        COSFilterInputStream instance = new COSFilterInputStream(new ByteArrayInputStream(new byte[0]), new int[]{0});
        int result = instance.read();
        Assertions.assertEquals(-1, result);
    }

    @Test
    void readIncrementsPosition() throws IOException {
        byte[] inputData = new byte[]{1, 2, 3};
        COSFilterInputStream instance = new COSFilterInputStream(new ByteArrayInputStream(inputData), new int[]{0});
        int firstByte = instance.read();
        int secondByte = instance.read();
        Assertions.assertEquals(1, firstByte);
        Assertions.assertEquals(2, secondByte);
        // TODO: Add assertion to verify position increment if position is accessible.
    }

    @Test
    void readThrowsIOExceptionOnInvalidInput() throws Exception {
        COSFilterInputStream instance = new COSFilterInputStream((InputStream) null, new int[]{0});
        Assertions.assertThrows(IOException.class, () -> instance.read());
    }
}