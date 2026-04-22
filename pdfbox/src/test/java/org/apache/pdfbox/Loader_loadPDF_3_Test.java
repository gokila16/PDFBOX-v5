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

public class Loader_loadPDF_3_Test
{
    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException
    {
        // Setup
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        // Method calls
        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias);
        document.close();

        // Assertions
        Assertions.assertNotNull(document);
    }

    @Test
    void loadEncryptedPdfWithWrongPasswordThrowsInvalidPasswordException() throws Exception
    {
        // Setup
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-40bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrong_password";
        InputStream keyStore = null;
        String alias = null;

        // Method calls
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias));
        
        // Assertions
        // The assertThrows call itself verifies the expected exception.
    }
}