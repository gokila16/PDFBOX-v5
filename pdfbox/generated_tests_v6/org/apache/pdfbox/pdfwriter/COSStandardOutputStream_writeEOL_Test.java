package org.apache.pdfbox.pdfwriter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSStandardOutputStream_writeEOL_Test {

    private class COSStandardOutputStream extends FilterOutputStream {
        private boolean onNewLine = true;
        private static final byte[] EOL = new byte[]{10}; // Assuming EOL is a newline byte

        protected COSStandardOutputStream(OutputStream out) {
            super(out);
        }

        public void writeEOL() throws IOException {
            if (!isOnNewLine()) {
                write(EOL);
                setOnNewLine(true);
            }
        }

        public boolean isOnNewLine() {
            return onNewLine;
        }

        public void setOnNewLine(boolean onNewLine) {
            this.onNewLine = onNewLine;
        }
    }

    @Test
    void writeEOL_happyPath() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream((OutputStream) null);
        instance.writeEOL();
        Assertions.assertTrue(instance.isOnNewLine(), "Expected to be on a new line after writeEOL()");
    }

    @Test
    void writeEOL_alreadyOnNewLine() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream((OutputStream) null);
        instance.setOnNewLine(true);
        instance.writeEOL();
        Assertions.assertTrue(instance.isOnNewLine(), "Expected to remain on a new line after writeEOL()");
    }

    @Test
    void writeEOL_ioException() throws IOException {
        COSStandardOutputStream instance = new COSStandardOutputStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Forced IOException");
            }
        });
        Assertions.assertThrows(IOException.class, () -> instance.writeEOL(), "Expected IOException to be thrown");
    }
}