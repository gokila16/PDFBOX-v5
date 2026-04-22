package org.apache.pdfbox;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.pdfbox.Loader;

public class Loader_loadPDF_1_Test
{
    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException, URISyntaxException
    {
        // Setup
        URL resourceUrl = getClass().getClassLoader().getResource("input/cweb.pdf");
        URI resourceUri = resourceUrl.toURI();
        File file = new File(resourceUri);
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        // Method calls & Assertions
        PDDocument document = Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction);
        assertNotNull(document);
        assertDoesNotThrow(() -> document.close());
    }

    @Test
    void loadEncryptedPdfWithCorrectPassword() throws IOException, URISyntaxException
    {
        // Setup
        URL resourceUrl = getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        URI resourceUri = resourceUrl.toURI();
        File file = new File(resourceUri);
        String password = "userpassword"; // Corrected password for PasswordSample-128bit.pdf
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        // Method calls & Assertions
        PDDocument document = Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction);
        assertNotNull(document);
        assertDoesNotThrow(() -> document.close());
    }

    @Test
    void throwInvalidPasswordExceptionWhenLoadingEncryptedPdfWithIncorrectPassword() throws URISyntaxException
    {
        // Setup
        URL resourceUrl = getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
        URI resourceUri = resourceUrl.toURI();
        File file = new File(resourceUri);
        String password = "wrong_password";
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        // Method calls & Assertions
        assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));
    }
}