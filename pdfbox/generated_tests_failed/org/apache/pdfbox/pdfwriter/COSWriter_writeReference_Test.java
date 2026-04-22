package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSWriter_writeReference_Test {

    // Helper class as specified in the test plan setup for Branch 2
    private static class ThrowingOutputStream extends OutputStream {
        private int writeCount = 0;
        private final int failAfterWrites;

        public ThrowingOutputStream(int failAfterWrites) {
            this.failAfterWrites = failAfterWrites;
        }

        @Override
        public void write(int b) throws IOException {
            writeCount++;
            if (writeCount > failAfterWrites) {
                throw new IOException("Simulated write error");
            }
        }

        @Override
        public void write(byte[] b, int off, int len) throws IOException {
            writeCount++;
            if (writeCount > failAfterWrites) {
                throw new IOException("Simulated write error");
            }
        }
    }

    @Test
    void writeReferenceSuccessfullyWritesObjectKey() throws IOException {
        // Setup
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        // The COSObject constructor should be used to set object and generation numbers.
        // The methods setObjectNumber and setGenerationNumber are not publicly available on COSObject.
        COSObjectKey key = new COSObjectKey(123L, 0);
        COSObject cosObject = new COSObject(COSInteger.get(1), key);
        COSBase obj = cosObject;

        // Method calls
        writer.writeReference(obj);

        // Assertions
        String expectedOutput = "123 0 R";
        byte[] expectedBytes = expectedOutput.getBytes(StandardCharsets.ISO_8859_1);
        byte[] actualBytes = outputStream.toByteArray();
        Assertions.assertArrayEquals(expectedBytes, actualBytes);
    }

    @Test
    void writeReferenceThrowsIOExceptionWhenOutputStreamFails() throws Exception {
        // Setup
        OutputStream outputStream = new ThrowingOutputStream(0); // Configure to fail on the first write call
        COSWriter writer = new COSWriter(outputStream);
        // The COSObject constructor should be used to set object and generation numbers.
        // The methods setObjectNumber and setGenerationNumber are not publicly available on COSObject.
        COSObjectKey key = new COSObjectKey(123L, 0);
        COSObject cosObject = new COSObject(COSInteger.get(1), key);
        COSBase obj = cosObject;

        // Method calls and Assertions
        Assertions.assertThrows(IOException.class, () -> writer.writeReference(obj));
        // The assertThrows call itself verifies that an IOException is thrown.
    }
}