package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;

public class Loader_loadPDF_4_Test {

    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException {
        // Setup:
        // The previous attempt to use "org/apache/pdfbox/cweb.pdf" still resulted in a NullPointerException,
        // indicating the resource was not found at that path.
        // Following the "HOW TO CONSTRUCT EACH INPUT" instruction, the resource path should be "cweb.pdf".
        // This implies "cweb.pdf" is located at the root of the test classpath.
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        
        // Ensure the resource was found. If _is_randomAccessRead is null, the test environment is misconfigured
        // or the resource is missing, which would lead to the NullPointerException.
        // This check is added for robustness, though the primary fix is the path itself.
        if (_is_randomAccessRead == null) {
            throw new IOException("Test resource 'cweb.pdf' not found on classpath.");
        }

        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_encryptedDocumentWithCorrectPassword_returnsPDDocument() throws IOException {
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "owner";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_encryptedDocumentWithIncorrectPassword_throwsInvalidPasswordException() throws IOException {
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrong_password";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        // Assertions:
        // (Exception is asserted by assertThrows)
    }

    @Test
    void loadPDF_nonPDFContent_throwsIOException() throws IOException {
        // Setup:
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        // Assertions:
        // (Exception is asserted by assertThrows)
    }

    @Test
    void loadPDF_emptyRandomAccessRead_throwsIOException() throws IOException, URISyntaxException {
        // Setup:
        File tempFile = File.createTempFile("empty", ".pdf");
        tempFile.deleteOnExit();
        InputStream _is_randomAccessRead = new FileInputStream(tempFile);
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        // Assertions:
        // (Exception is asserted by assertThrows)
        _is_randomAccessRead.close(); // Ensure stream is closed
    }

    @Test
    void loadPDF_nullRandomAccessRead_throwsNullPointerException() throws IOException {
        // Setup:
        RandomAccessRead randomAccessRead = null;
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;
        
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        // Assertions:
        // (Exception is asserted by assertThrows)
    }
}