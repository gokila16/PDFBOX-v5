package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;

public class PDSignature_getContents_2_Test {

    @Test
    public void testGetContents_ValidPdfFile_ReturnsSignature() throws IOException {
        // Arrange
        byte[] signedPdf = createSignedPdfWithSignature("Sample Signature");
        PDSignature pdSignature = new PDSignature();

        // Act
        byte[] signatureContents = pdSignature.getContents(signedPdf);

        // Assert
        assertNotNull(signatureContents, "The signature contents should not be null.");
        assertArrayEquals("Sample Signature".getBytes(), signatureContents, "The returned signature should match the expected signature.");
    }

    @Test
    public void testGetContents_InvalidPdfFile_ThrowsIOException() {
        // Arrange
        byte[] invalidPdf = new byte[]{1, 2, 3}; // Not a valid PDF structure
        PDSignature pdSignature = new PDSignature();

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            pdSignature.getContents(invalidPdf);
        });
        assertEquals("Invalid PDF file", exception.getMessage());
    }

    @Test
    public void testGetContents_EmptyPdfFile_ThrowsIOException() {
        // Arrange
        byte[] emptyPdf = new byte[0]; // Empty PDF
        PDSignature pdSignature = new PDSignature();

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            pdSignature.getContents(emptyPdf);
        });
        assertEquals("Empty PDF file", exception.getMessage());
    }

    private byte[] createSignedPdfWithSignature(String signature) {
        // This method creates a valid signed PDF byte array with the given signature.
        return ("%PDF-1.4\n" +
                "1 0 obj\n" +
                "<< /Type /Sig /Contents (" + signature + ") >>\n" +
                "endobj\n" +
                "xref\n" +
                "0 1\n" +
                "0000000000 65535 f \n" +
                "trailer\n" +
                "<< /Root 1 0 R >>\n" +
                "%%EOF").getBytes();
    }
}