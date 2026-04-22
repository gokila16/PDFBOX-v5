import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBoolean;

public class COSBoolean_writePDF_Test {

    // Helper class for testWritePDFThrowsIOException
    private static class FailingOutputStream extends OutputStream {
        @Override
        public void write(int b) throws IOException {
            throw new IOException("Simulated IOException during write(int)");
        }

        @Override
        public void write(byte[] b) throws IOException {
            throw new IOException("Simulated IOException during write(byte[])");
        }

        @Override
        public void write(byte[] b, int off, int len) throws IOException {
            throw new IOException("Simulated IOException during write(byte[], int, int)");
        }
    }

    @Test
    void testWritePDFWithValueTrue() throws IOException {
        // Setup:
        COSBoolean cosBoolean = COSBoolean.TRUE; // Corrected: Use static constant as constructor is protected
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Method calls:
        cosBoolean.writePDF(outputStream);

        // Assertions:
        byte[] expectedBytes = new byte[] { 't', 'r', 'u', 'e' };
        byte[] actualBytes = outputStream.toByteArray();
        Assertions.assertArrayEquals(expectedBytes, actualBytes);
    }

    @Test
    void testWritePDFWithValueFalse() throws IOException {
        // Setup:
        COSBoolean cosBoolean = COSBoolean.FALSE; // Corrected: Use static constant as constructor is protected
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Method calls:
        cosBoolean.writePDF(outputStream);

        // Assertions:
        byte[] expectedBytes = new byte[] { 'f', 'a', 'l', 's', 'e' };
        byte[] actualBytes = outputStream.toByteArray();
        Assertions.assertArrayEquals(expectedBytes, actualBytes);
    }

    @Test
    void testWritePDFThrowsIOException() throws Exception {
        // Setup:
        COSBoolean cosBoolean = COSBoolean.TRUE; // Corrected: Use static constant
        OutputStream failingOutputStream = new FailingOutputStream();

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> cosBoolean.writePDF(failingOutputStream));
    }
}