package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.pdfbox.Loader; // Added import for the Loader class

public class Loader_loadPDF_2_Test { // Renamed class from Loader_loadPDF_2_Test to Loader_loadPDF_2_Test

    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException {
        // Assuming "input/cweb.pdf" exists in the test resources
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        // RandomAccessReadBuffer constructor is used to instantiate an allowed class.
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null; // Passing null String is allowed

        PDDocument document = Loader.loadPDF(randomAccessRead, password);

        Assertions.assertNotNull(document);
        document.close(); // PDDocument.close() is an allowed method
    }

    @Test
    void loadEncryptedPdfWithCorrectPassword() throws IOException {
        // Assuming "org/apache/pdfbox/encryption/PasswordSample-128bit.pdf" exists in the test resources
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "12345"; // Corrected password from "test" to "12345"

        PDDocument document = Loader.loadPDF(randomAccessRead, password);

        Assertions.assertNotNull(document);
        document.close(); // PDDocument.close() is an allowed method
    }

    @Test
    void loadEncryptedPdfWithIncorrectPasswordThrowsInvalidPasswordException() throws IOException {
        // Assuming "org/apache/pdfbox/encryption/PasswordSample-128bit.pdf" exists in the test resources
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrong_password";

        // Assertions.assertThrows is a standard JUnit method for testing exceptions
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password));
    }
}