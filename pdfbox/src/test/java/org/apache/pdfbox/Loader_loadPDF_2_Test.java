package org.apache.pdfbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.IOUtils; // Included as per planned imports, though not directly used in Loader.loadPDF(RAR, String)
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;

// Assuming Loader class is in the same package or implicitly available.
// If Loader is in org.apache.pdfbox.pdmodel, then 'import org.apache.pdfbox.pdmodel.Loader;' would be needed,
// but it's not in the planned imports, so assuming it's in org.apache.pdfbox.
public class Loader_loadPDF_2_Test {

    @Test
    void loadUnencryptedPdfSuccessfully() throws IOException, URISyntaxException {
        // Setup:
        InputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        PDDocument document = null;
        try {
            _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = null;

            // Method calls:
            document = Loader.loadPDF(randomAccessRead, password);

            // Assertions:
            Assertions.assertNotNull(document);
        } finally {
            if (document != null) {
                document.close();
            }
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
    }

    @Test
    void loadUnencryptedPdfWithEmptyPasswordSuccessfully() throws IOException, URISyntaxException {
        // Setup:
        InputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        PDDocument document = null;
        try {
            _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = "";

            // Method calls:
            document = Loader.loadPDF(randomAccessRead, password);

            // Assertions:
            Assertions.assertNotNull(document);
        } finally {
            if (document != null) {
                document.close();
            }
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
    }

    @Test
    void loadEncryptedPdfWithCorrectPassword() throws IOException, URISyntaxException {
        // Setup:
        InputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        PDDocument document = null;
        try {
            _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = "owner";

            // Method calls:
            document = Loader.loadPDF(randomAccessRead, password);

            // Assertions:
            Assertions.assertNotNull(document);
        } finally {
            if (document != null) {
                document.close();
            }
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
    }

    @Test
    void loadEncryptedPdfWithIncorrectPassword() throws IOException, URISyntaxException {
        // Setup:
        InputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        try {
            _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-128bit.pdf");
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = "wrong_password";

            // Method calls:
            Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password));
        } finally {
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
        // Assertions: Exception assertion covers this
    }

    @Test
    void loadCorruptPdfThrowsIOException() throws IOException {
        // Setup:
        File tempFile = File.createTempFile("corrupt", ".pdf");
        FileInputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(new byte[] { 0x25, 0x50, 0x44, 0x46, 0x0A, 0x01, 0x02, 0x03, 0x04, 0x05 }); // Starts with %PDF but then garbage
        }
        try {
            _is_randomAccessRead = new FileInputStream(tempFile);
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = null;
            tempFile.deleteOnExit();

            // Method calls:
            Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password));
        } finally {
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
        // Assertions: Exception assertion covers this
    }

    @Test
    void loadNonPdfFileThrowsIOException() throws IOException, URISyntaxException {
        // Setup:
        InputStream _is_randomAccessRead = null;
        RandomAccessReadBuffer randomAccessRead = null;
        try {
            _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf.txt");
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = null;

            // Method calls:
            Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password));
        } finally {
            if (randomAccessRead != null) {
                randomAccessRead.close();
            }
            if (_is_randomAccessRead != null) {
                _is_randomAccessRead.close();
            }
        }
        // Assertions: Exception assertion covers this
    }

    @Test
    void loadWithNullRandomAccessReadThrowsNPE() throws Exception {
        // Setup:
        RandomAccessRead randomAccessRead = null;
        String password = null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(randomAccessRead, password));
        // Assertions: Exception assertion covers this
    }
}