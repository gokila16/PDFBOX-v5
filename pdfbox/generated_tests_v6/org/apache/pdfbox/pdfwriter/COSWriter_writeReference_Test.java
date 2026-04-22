package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSWriter_writeReference_Test {

    private static final byte[] SPACE = new byte[] { ' ' };
    private static final byte[] REFERENCE = " REFERENCE".getBytes(StandardCharsets.ISO_8859_1);

    private OutputStream getStandardOutput() {
        return new ByteArrayOutputStream();
    }

    private COSObjectKey getObjectKey(COSBase obj) throws IOException {
        if (obj instanceof COSObject) {
            return ((COSObject) obj).getCOSObjectKey(); // Corrected method name
        }
        throw new IOException("Invalid COSObject");
    }

    public void writeReference(COSBase obj) throws IOException {
        COSObjectKey key = getObjectKey(obj);
        OutputStream outputStream = getStandardOutput(); // Store outputStream in a variable
        outputStream.write(String.valueOf(key.getNumber()).getBytes(StandardCharsets.ISO_8859_1));
        outputStream.write(SPACE);
        outputStream.write(String.valueOf(key.getGeneration()).getBytes(StandardCharsets.ISO_8859_1));
        outputStream.write(SPACE);
        outputStream.write(REFERENCE);
    }

    @Test
    public void writeReference_happyPath() throws IOException {
        COSObject obj = new COSObject(new COSObjectKey(1, 0));
        OutputStream outputStream = new ByteArrayOutputStream();
        writeReference(obj);
        Assertions.assertEquals("1 0 REFERENCE", outputStream.toString(StandardCharsets.ISO_8859_1));
    }

    @Test
    public void writeReference_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> writeReference(null));
    }

    @Test
    public void writeReference_invalidCOSObject() throws Exception {
        COSBase invalidObj = new COSBase() {};
        Assertions.assertThrows(IOException.class, () -> writeReference(invalidObj));
    }
}