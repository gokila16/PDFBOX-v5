package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Loader_loadPDF_4_Test {

    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("input/compression/unencrypted.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(is);
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        
        assertNotNull(document);
        
        document.close();
    }

    @Test
    void loadEncryptedPdfWithCorrectPassword() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(is);
        String password = "user";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        
        assertNotNull(document);
        
        document.close();
    }

    @Test
    void loadEncryptedPdfWithIncorrectPasswordThrowsException() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(is);
        String password = "incorrect_password";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
    }
}