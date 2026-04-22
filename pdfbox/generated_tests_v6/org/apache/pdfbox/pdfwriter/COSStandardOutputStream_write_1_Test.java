package org.apache.pdfbox.pdfwriter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSStandardOutputStream_write_1_Test {

    private static class COSStandardOutputStream extends FilterOutputStream {
        private int position;

        protected COSStandardOutputStream(OutputStream out) {
            super(out);
        }

        public void write(int b) throws IOException {
            setOnNewLine(false);
            out.write(b);
            position++;
        }

        private void setOnNewLine(boolean onNewLine) {
            // Implementation not shown
        }
    }

    @Test
    void writeSingleByte_happyPath() throws IOException {
        OutputStream outputStream = new OutputStream() {
            private StringBuilder builder = new StringBuilder();

            @Override
            public void write(int b) {
                builder.append((char) b);
            }

            public String getOutput() {
                return builder.toString();
            }
        };

        COSStandardOutputStream instance = new COSStandardOutputStream(outputStream);
        int b = 0;
        instance.write(b);
        String output = ((OutputStream) outputStream).getOutput();
        Assertions.assertEquals("", output);
    }

    @Test
    void writeSingleByte_edgeCase() throws IOException {
        OutputStream outputStream = new OutputStream() {
            private StringBuilder builder = new StringBuilder();

            @Override
            public void write(int b) {
                builder.append((char) b);
            }

            public String getOutput() {
                return builder.toString();
            }
        };

        COSStandardOutputStream instance = new COSStandardOutputStream(outputStream);
        int b = 255;
        instance.write(b);
        String output = ((OutputStream) outputStream).getOutput();
        Assertions.assertEquals("", output);
    }

    @Test
    void writeSingleByte_ioException() throws IOException {
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Test IOException");
            }
        };

        COSStandardOutputStream instance = new COSStandardOutputStream(outputStream);
        int b = 0;
        Assertions.assertThrows(IOException.class, () -> instance.write(b));
    }
}