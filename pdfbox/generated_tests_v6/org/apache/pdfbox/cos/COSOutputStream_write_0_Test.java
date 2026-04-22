package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSOutputStream_write_0_Test {

    private class TestFilterOutputStream extends FilterOutputStream {
        public TestFilterOutputStream(OutputStream out) {
            super(out);
        }

        public void write(byte[] b, int off, int len) throws IOException {
            if (out != null) { // Changed 'buffer' to 'out'
                out.write(b, off, len);
            } else {
                super.write(b, off, len);
            }
        }
    }

    private TestFilterOutputStream receiver;

    @Test
    public void happyPathTest() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        receiver = new TestFilterOutputStream(byteArrayOutputStream);
        byte[] b = new byte[]{1, 2, 3};
        int off = 0;
        int len = 3;

        receiver.write(b, off, len);
        byte[] actualOutput = byteArrayOutputStream.toByteArray();
        byte[] expectedOutput = new byte[]{1, 2, 3};

        Assertions.assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    public void nullBufferTest() throws IOException {
        receiver = new TestFilterOutputStream((OutputStream) null);
        byte[] b = new byte[]{1, 2, 3};
        int off = 0;
        int len = 3;

        Assertions.assertThrows(IOException.class, () -> receiver.write(b, off, len));
    }

    @Test
    public void invalidLengthTest() throws Exception {
        byte[] b = new byte[]{1, 2, 3};
        int off = 0;
        int len = -1;

        Assertions.assertThrows(IOException.class, () -> receiver.write(b, off, len));
    }
}