package org.apache.pdfbox.pdmodel.graphics.image.PNGConverter;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.image.PNGConverter.MultipleInputStream;

public class MultipleInputStream_read_1_Test {

    @Test
    public void happyPathReadTest() throws IOException {
        MultipleInputStream instance = new MultipleInputStream();
        byte[] b = new byte[10];
        int off = 0;
        int len = 10;
        int ret = instance.read(b, off, len);
        Assertions.assertTrue(ret > 0, "Expected to read more than 0 bytes");
    }

    @Test
    public void edgeCaseReadWithZeroLengthTest() throws IOException {
        MultipleInputStream instance = new MultipleInputStream();
        byte[] b = new byte[10];
        int off = 0;
        int len = 0;
        int ret = instance.read(b, off, len);
        Assertions.assertEquals(0, ret, "Expected to read 0 bytes when length is 0");
    }

    @Test
    public void exceptionOnNullByteArrayTest() throws Exception {
        MultipleInputStream instance = new MultipleInputStream();
        int off = 0;
        int len = 10;
        Assertions.assertThrows(NullPointerException.class, () -> instance.read(null, off, len));
    }
}