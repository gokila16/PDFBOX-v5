package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class PDSignature_getContents_1_Test {

    @Test
    public void testGetContents_ValidPdfInput_ReturnsSignatureBytes() throws IOException {
        // Arrange: Create a sample signed PDF input stream
        String samplePdfWithSignature = "%PDF-1.4\n" +
                "1 0 obj\n" +
                "<< /Type /Sig\n" +
                "/Filter /Adobe.PPKMS\n" +
                "/ByteRange [0 100 200 300]\n" +
                "/Contents <1234567890abcdef>\n" +
                ">>\n" +
                "endobj\n" +
                "xref\n" +
                "0 1\n" +
                "0000000000 65535 f \n" +
                "trailer\n" +
                "<< /Root 1 0 R >>\n" +
                "%%EOF";
        
        InputStream pdfInputStream = new ByteArrayInputStream(samplePdfWithSignature.getBytes());

        PDSignature pdSignature = new PDSignature(); // Assuming PDSignature is the class containing getContents method

        // Act: Call the method under test
        byte[] signatureBytes = pdSignature.getContents(pdfInputStream);

        // Assert: Verify that the returned byte array matches the expected signature content
        byte[] expectedSignatureBytes = new byte[] { 0x12, 0x34, 0x56, 0x78, 0x90, (byte) 0xab, (byte) 0xcd, (byte) 0xef };
        Assertions.assertArrayEquals(expectedSignatureBytes, signatureBytes, "The returned signature bytes do not match the expected signature.");
    }

    @Test
    public void testGetContents_InvalidPdfInput_ThrowsIOException() {
        // Arrange: Create an invalid PDF input stream
        InputStream invalidPdfInputStream = new ByteArrayInputStream(new byte[] { 0x00 });

        PDSignature pdSignature = new PDSignature(); // Assuming PDSignature is the class containing getContents method

        // Act & Assert: Verify that an IOException is thrown
        Assertions.assertThrows(IOException.class, () -> {
            pdSignature.getContents(invalidPdfInputStream);
        });
    }

    @Test
    public void testGetContents_EmptyByteRange_ThrowsIndexOutOfBoundsException() {
        // Arrange: Create a PDF input stream with an empty byte range
        String samplePdfWithEmptyByteRange = "%PDF-1.4\n" +
                "1 0 obj\n" +
                "<< /Type /Sig\n" +
                "/Filter /Adobe.PPKMS\n" +
                "/ByteRange []\n" + // Empty byte range
                "/Contents <1234567890abcdef>\n" +
                ">>\n" +
                "endobj\n" +
                "xref\n" +
                "0 1\n" +
                "0000000000 65535 f \n" +
                "trailer\n" +
                "<< /Root 1 0 R >>\n" +
                "%%EOF";
        
        InputStream pdfInputStream = new ByteArrayInputStream(samplePdfWithEmptyByteRange.getBytes());

        PDSignature pdSignature = new PDSignature(); // Assuming PDSignature is the class containing getContents method

        // Act & Assert: Verify that an IndexOutOfBoundsException is thrown
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            pdSignature.getContents(pdfInputStream);
        });
    }
}