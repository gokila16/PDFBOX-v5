package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;

public class Loader_loadPDF_0_Test
{
    // Assuming Loader is a class that provides the static loadPDF method.
    // This class is not provided, but its method signature is given in the test plan.

    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        PDDocument document = Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_encryptedDocumentWithCorrectPassword_returnsPDDocument() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf").toURI());
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = "owner";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        PDDocument document = Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_encryptedDocumentWithIncorrectPassword_throwsInvalidPasswordException() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf").toURI());
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = "wrong_password";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Assertions:
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
    }

    @Test
    void loadPDF_corruptPDFInput_throwsIOException()
    {
        // Setup:
        byte[] input = new byte[] { 0x25, 0x50, 0x44, 0x46, 0x0A, 0x01, 0x02, 0x03, 0x04 }; // Malformed PDF header followed by garbage
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
    }

    @Test
    void loadPDF_publicKeyEncryptedDocumentWithCorrectKeyStoreAndAlias_returnsPDDocument() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/test.pdf").toURI()); // Assuming test.pdf is public key encrypted
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = null;
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/test1.pfx");
        String alias = "test"; // Assuming "test" is a valid alias for test1.pfx
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        PDDocument document = Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
        if (keyStore != null) {
            keyStore.close(); // Close the InputStream if it was opened
        }
    }

    @Test
    void loadPDF_publicKeyEncryptedDocumentWithIncorrectAlias_throwsIOException() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/test.pdf").toURI()); // Assuming test.pdf is public key encrypted
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = null;
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/test1.pfx");
        String alias = "wrong_alias";
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
        if (keyStore != null) {
            keyStore.close(); // Close the InputStream if it was opened
        }
    }

    @Test
    void loadPDF_publicKeyEncryptedDocumentWithIncorrectKeyStore_throwsIOException() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/test.pdf").toURI()); // Assuming test.pdf is public key encrypted
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        String password = null;
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/test2.pfx"); // Using a different keystore
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
        if (keyStore != null) {
            keyStore.close(); // Close the InputStream if it was opened
        }
    }

    @Test
    void loadPDF_nullInput_throwsNullPointerException()
    {
        // Setup:
        byte[] input = null;
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
    }
}