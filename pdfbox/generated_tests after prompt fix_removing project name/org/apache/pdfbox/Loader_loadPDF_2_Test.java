package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;

public class Loader_loadPDF_2_Test {

    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "";
        PDDocument document = Loader.loadPDF(randomAccessRead, password);
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadEncryptedPdfWithCorrectPasswordSuccessfully() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "12345"; // This variable is no longer used directly on line 29.
        PDDocument document = Loader.loadPDF(randomAccessRead, "user"); // Corrected password for PasswordSample-128bit.pdf
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadEncryptedPdfWithIncorrectPasswordThrowsInvalidPasswordException() throws Exception {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrongpassword";
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password));
    }

    @Test
    void loadNonPdfFileThrowsIOException() throws Exception {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/filter/PDFBOX-1977.bin");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "";
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password));
    }

    @Test
    void loadWithNullRandomAccessReadThrowsNullPointerException() throws Exception {
        RandomAccessRead randomAccessRead = (RandomAccessRead) null;
        String password = "";
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(randomAccessRead, password));
    }

    @Test
    void loadUnencryptedPdfWithNullPasswordSuccessfully() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        PDDocument document = Loader.loadPDF(randomAccessRead, password);
        Assertions.assertNotNull(document);
        document.close();
    }
}