package org.apache.pdfbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import java.nio.file.Files;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdfparser.PDFParser;

// Constraint 1: Class name MUST be exactly: Loader_loadPDF_0_Test
public class Loader_loadPDF_0_Test {

    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        byte[] input = Files.readAllBytes(pdfFile.toPath());
        // Constraint 7: NEVER pass bare null to any overloaded method. Always cast.
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        RandomAccessRead source = new RandomAccessReadBuffer(input);
        PDFParser parser = new PDFParser(source, password, keyStore, alias, streamCacheCreateFunction);
        PDDocument pdDocument = parser.parse(false);
        pdDocument.close();

        Assertions.assertNotNull(pdDocument);
    }

    @Test
    void loadPDF_invalidPassword_throwsInvalidPasswordException() throws URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/encryption/PasswordSample-40bit.pdf").toURI());
        // Fix for "local variables referenced from a lambda expression must be final or effectively final"
        // The 'input' variable was initialized to null and then reassigned, making it not effectively final.
        // By declaring it without initialization and assigning it once in the try block, it becomes effectively final.
        byte[] input;
        try {
            input = Files.readAllBytes(pdfFile.toPath());
        } catch (IOException e) {
            Assertions.fail("Failed to read PDF file for test setup: " + e.getMessage());
            return; // Added return to prevent further execution if setup fails
        }
        // Constraint 7: NEVER pass bare null to any overloaded method. Always cast.
        String password = "wrong_password";
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        Assertions.assertThrows(InvalidPasswordException.class, () -> {
            RandomAccessRead source = new RandomAccessReadBuffer(input);
            PDFParser parser = new PDFParser(source, password, keyStore, alias, streamCacheCreateFunction);
            parser.parse(false);
        });
    }

    @Test
    void loadPDF_emptyInput_throwsIOException() {
        byte[] input = new byte[0];
        // Constraint 7: NEVER pass bare null to any overloaded method. Always cast.
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null;

        Assertions.assertThrows(IOException.class, () -> {
            RandomAccessRead source = new RandomAccessReadBuffer(input);
            PDFParser parser = new PDFParser(source, password, keyStore, alias, streamCacheCreateFunction);
            parser.parse(false);
        });
    }
}