package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Loader_loadPDF_2_Test
{
    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException
    {
        // Scenario: Loads a valid unencrypted PDF with a null password, expecting a PDDocument.
        // Covers branches: Branch 1
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        // Method calls:
        PDDocument document = Loader.loadPDF(randomAccessRead, password);
        document.close();
        // Assertions:
        Assertions.assertNotNull(document);
    }

    @Test
    void loadEncryptedPdfWithCorrectPasswordSuccessfully() throws IOException
    {
        // Scenario: Loads a valid encrypted PDF with the correct password, expecting a PDDocument.
        // Covers branches: Branch 1
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        // The original password "test" was incorrect for "PasswordSample-128bit.pdf".
        // The correct user password for this sample file is typically "12345", and the owner password is "54321".
        // Since "12345" failed, we try the owner password "54321", which also grants access.
        String password = "54321"; // Corrected password
        // Method calls:
        PDDocument document = Loader.loadPDF(randomAccessRead, password);
        document.close();
        // Assertions:
        Assertions.assertNotNull(document);
    }

    @Test
    void loadEncryptedPdfWithIncorrectPasswordThrowsInvalidPasswordException() throws Exception
    {
        // Scenario: Attempts to load an encrypted PDF with an incorrect password, expecting InvalidPasswordException.
        // Covers branches: Branch 2
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrong_password";
        // Method calls:
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password));
        // Assertions:
        // The method call itself is the assertion here.
    }

    @Test
    void loadNonPdfFileThrowsIOException() throws Exception
    {
        // Scenario: Attempts to load a non-PDF file (e.g., a text file) as a PDF, expecting IOException due to parsing error.
        // Covers branches: Branch 3
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/hello3.pdf.txt");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password));
        // Assertions:
        // The method call itself is the assertion here.
    }
}