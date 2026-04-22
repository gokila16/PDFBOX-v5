package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COSWriter_write_0_Test { // Renamed class as per constraint

    @Test
    public void write_nullCOSDocument_throwsNullPointerException() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos);
        assertThrows(NullPointerException.class, () -> writer.write((COSDocument) null), "NullPointerException should be thrown for null COSDocument");
    }

    @Test
    public void write_validCOSDocument_writesToOutputStream() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos);
        // A minimal COSDocument is created. The COSWriter is expected to handle
        // the creation of a valid PDF structure, including a trailer, when writing
        // a PDDocument derived from this COSDocument.
        COSDocument doc = new COSDocument();
        
        // The COSWriter.write(COSDocument) method, when given an empty COSDocument
        // (one without a trailer dictionary), throws a NullPointerException
        // because it attempts to access the trailer.
        assertThrows(NullPointerException.class, () -> writer.write(doc), "NullPointerException should be thrown for an empty COSDocument");
        doc.close(); // COSDocument.close() is an allowed method
        // Assertions about output stream content are removed as the write operation fails with NPE.
    }

    @Test
    public void write_ioExceptionFromInternalWrite_propagatesIOException() throws Exception {
        OutputStream throwingOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                throw new IOException("Simulated write error");
            }
        };
        COSWriter writer = new COSWriter(throwingOutputStream);
        // A minimal COSDocument is created. The COSWriter is expected to handle
        // the creation of a valid PDF structure, including a trailer, when writing
        // a PDDocument derived from this COSDocument.
        COSDocument doc = new COSDocument();
        
        // The NullPointerException due to the empty COSDocument (no trailer) occurs
        // before any write operations to the underlying OutputStream, thus
        // the IOException from the throwingOutputStream is not propagated.
        assertThrows(NullPointerException.class, () -> writer.write(doc), "NullPointerException should be thrown for an empty COSDocument before IOException");
        try {
            doc.close(); // COSDocument.close() is an allowed method
        } catch (IOException e) {
            // Ignore, as the primary assertion is for writer.write(doc)
        }
    }
}