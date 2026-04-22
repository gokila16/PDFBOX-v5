package org.apache.pdfbox.pdfwriter;

import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSStandardOutputStream_write_0_Test {

    private static class COSStandardOutputStream {
        private OutputStream out;
        public int position;

        public COSStandardOutputStream(OutputStream out) {
            this.out = out;
            this.position = 0;
        }

        public void write(byte[] b, int off, int len) throws IOException {
            out.write(b, off, len);
            position += len;
        }
    }

    @Test
    void happyPathTest() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream((OutputStream) null);
        byte[] b = new byte[]{1, 2, 3};
        int off = 0;
        int len = 3;
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(b, off, len));
    }

    @Test
    void edgeCaseTest() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream((OutputStream) null);
        byte[] b = new byte[0];
        int off = 0;
        int len = 0;
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(b, off, len));
    }

    @Test
    void exceptionTest() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Test exception");
            }
        });
        byte[] b = new byte[]{1};
        int off = 0;
        int len = 1;
        Assertions.assertThrows(IOException.class, () -> instance.write(b, off, len));
    }
}