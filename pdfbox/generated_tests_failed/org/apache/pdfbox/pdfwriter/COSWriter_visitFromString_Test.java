package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdfwriter.compress.COSWriterCompressionPool;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.StandardSecurityHandler;

public class COSWriter_visitFromString_Test
{
    @Test
    @DisplayName("visitFromString_willEncryptIsTrue_throwsNullPointerExceptionIfCurrentObjectKeyIsNull")
    void visitFromString_willEncryptIsTrue_throwsNullPointerExceptionIfCurrentObjectKeyIsNull()
    {
        // Setup:
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDDocument pdDocument = new PDDocument();
        // Corrected encryption setup: PDDocument.protect() is the public API to enable encryption.
        // The StandardProtectionPolicy constructor does not take a boolean as its last argument.
        StandardProtectionPolicy policy = new StandardProtectionPolicy("owner", "user", (AccessPermission) null);
        try {
            pdDocument.protect(policy); // Changed encrypt to protect
        } catch (Exception e) { // Catch CryptographyException or IOException
            throw new RuntimeException(e);
        }
        // Original lines 28-30 were incorrect for setting up encryption on PDDocument.

        CompressParameters compressParameters = new CompressParameters();
        // Corrected COSWriterCompressionPool constructor
        COSWriterCompressionPool compressionPool = new COSWriterCompressionPool(pdDocument, compressParameters);
        // The COSWriter constructor error was a cascade from the COSWriterCompressionPool error.
        // COSWriter does not have a constructor with 5 arguments (OutputStream, PDDocument, COSWriterCompressionPool, CompressParameters, boolean).
        // A common constructor in PDFBox versions that support PDDocument in COSWriter is COSWriter(OutputStream, PDDocument).
        COSWriter writer = new COSWriter(outputStream, pdDocument);
        // `writer.currentObjectKey` is implicitly null here, as it's an internal field not set by the constructor or any public method.
        COSString cosString = new COSString("Hello World");

        // Method calls:
        Executable executable = () -> writer.visitFromString(cosString);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable, "Should throw NullPointerException if currentObjectKey is null when encryption is enabled");
    }

    @Test
    @DisplayName("visitFromString_willEncryptIsFalse_writesUnencryptedString")
    void visitFromString_willEncryptIsFalse_writesUnencryptedString() throws IOException
    {
        // Setup:
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDDocument pdDocument = new PDDocument();
        CompressParameters compressParameters = new CompressParameters();
        // Corrected COSWriterCompressionPool constructor
        COSWriterCompressionPool compressionPool = new COSWriterCompressionPool(pdDocument, compressParameters);
        // The COSWriter constructor error was a cascade from the COSWriterCompressionPool error.
        // COSWriter does not have a constructor with 5 arguments (OutputStream, PDDocument, COSWriterCompressionPool, CompressParameters, boolean).
        // A common constructor in PDFBox versions that support PDDocument in COSWriter is COSWriter(OutputStream, PDDocument).
        COSWriter writer = new COSWriter(outputStream, pdDocument);
        COSString cosString = new COSString("Hello World");

        // Method calls:
        writer.visitFromString(cosString);

        // Assertions:
        byte[] outputBytes = outputStream.toByteArray();
        String actualOutput = new String(outputBytes, StandardCharsets.US_ASCII);
        Assertions.assertEquals("(Hello World)", actualOutput, "Output should be the unencrypted string representation");
    }
}