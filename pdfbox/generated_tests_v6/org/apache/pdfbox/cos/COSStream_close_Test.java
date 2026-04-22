package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSStream_close_Test {

    @Test
    void closeMethodHappyPath() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        RandomAccessOutputStream randomAccessOutputStream = new RandomAccessOutputStream(byteArrayOutputStream);
        randomAccessOutputStream.close();
        Assertions.assertFalse(randomAccessOutputStream.isWriting());
    }

    @Test
    void closeMethodIOException() throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        RandomAccessOutputStream randomAccessOutputStream = new RandomAccessOutputStream(byteArrayOutputStream);
        // TODO: Setup a scenario that forces an IOException during close (e.g., using a mock or a specific stream).
        Assertions.assertThrows(IOException.class, () -> randomAccessOutputStream.close());
    }

    @Test
    void closeMethodNullPointerException() throws Exception {
        RandomAccessOutputStream randomAccessOutputStream = null;
        Assertions.assertThrows(NullPointerException.class, () -> randomAccessOutputStream.close());
    }
}