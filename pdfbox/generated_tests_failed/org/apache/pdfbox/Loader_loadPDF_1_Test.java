package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;

public class Loader_loadPDF_1_Test
{
    @Test
    @DisplayName("loadPDF_validFile_noPassword_returnsDocument")
    void loadPDF_validFile_noPassword_returnsDocument() throws URISyntaxException, IOException
    {
        // Setup:
        File file = new File(getClass().getClassLoader().getResource("input/cweb.pdf").toURI());
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        PDDocument document = Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction);

        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    @DisplayName("loadPDF_nonExistentFile_throwsIOException")
    void loadPDF_nonExistentFile_throwsIOException()
    {
        // Setup:
        File nonExistentFile = new File("non_existent_file_" + System.nanoTime() + ".pdf");
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(nonExistentFile, password, keyStore, alias, streamCacheCreateFunction));

        // Assertions:
        // Exception type is checked by assertThrows.
    }

    @Test
    @DisplayName("loadPDF_corruptFile_throwsIOException")
    void loadPDF_corruptFile_throwsIOException() throws IOException
    {
        // Setup:
        File corruptFile = File.createTempFile("corrupt", ".pdf");
        // An empty file is considered corrupt for PDF parsing.
        // No content is written, so the file remains empty.
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(corruptFile, password, keyStore, alias, streamCacheCreateFunction));

        // Assertions:
        // Exception type is checked by assertThrows.

        // Teardown:
        corruptFile.delete();
    }

    @Test
    @DisplayName("loadPDF_encryptedFile_correctPassword_returnsDocument")
    void loadPDF_encryptedFile_correctPassword_returnsDocument() throws URISyntaxException, IOException
    {
        // Setup:
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf").toURI());
        String password = "userpassword"; // Corrected password for PasswordSample-128bit.pdf
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        PDDocument document = Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction);

        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    @DisplayName("loadPDF_encryptedFile_incorrectPassword_throwsIOException")
    void loadPDF_encryptedFile_incorrectPassword_throwsIOException() throws URISyntaxException
    {
        // Setup:
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf").toURI());
        String password = "wrong_password";
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));

        // Assertions:
        // Exception type is checked by assertThrows.
    }

    @Test
    @DisplayName("loadPDF_nullFile_throwsNullPointerException")
    void loadPDF_nullFile_throwsNullPointerException()
    {
        // Setup:
        File file = null;
        String password = null;
        InputStream keyStore = null;
        String alias = null;
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));

        // Assertions:
        // Exception type is checked by assertThrows.
    }

    @Test
    @DisplayName("loadPDF_validFile_invalidKeyStore_throwsIOException")
    void loadPDF_validFile_invalidKeyStore_throwsIOException() throws URISyntaxException, IOException
    {
        // Setup:
        File file = new File(getClass().getClassLoader().getResource("input/cweb.pdf").toURI());
        String password = null;
        // Corrected resource path to ensure keyStore is not null
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf"); 
        keyStore.close(); // Close the stream to force an IOException when Loader tries to read from it
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));

        // Assertions:
        // Exception type is checked by assertThrows.

        // Teardown:
        // keyStore is already closed, no need to close again.
    }
}