import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.Loader; // Added import for the Loader class

public class Loader_loadPDF_3_Test { // Renamed class as per constraint 1

    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException {
        // Setup
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        try {
            // Method calls
            final PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias); // Fix: Made 'document' effectively final
            document.close(); // First close as per plan

            // Assertions
            Assertions.assertNotNull(document);
            Assertions.assertDoesNotThrow(() -> document.close()); // Second close as per plan
        } finally {
            // No explicit close for _is_randomAccessRead or randomAccessRead in the plan.
            // Following rule 15, no additional close calls are added here.
        }
    }

    @Test
    void loadPDF_emptyRandomAccessRead_throwsIOException() throws IOException {
        // Setup
        File tempFile = File.createTempFile("empty", ".pdf");
        tempFile.deleteOnExit();
        InputStream _is_randomAccessRead = new FileInputStream(tempFile);
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        // Method calls and Assertions
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias));
        
        // No explicit close for _is_randomAccessRead or randomAccessRead in the plan.
        // Following rule 15, no additional close calls are added here.
    }

    @Test
    void loadPDF_encryptedDocumentNullPassword_throwsInvalidPasswordException() throws IOException {
        // Setup
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-40bit.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        // Method calls and Assertions
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias));

        // No explicit close for _is_randomAccessRead or randomAccessRead in the plan.
        // Following rule 15, no additional close calls are added here.
    }

    @Test
    void loadPDF_nullRandomAccessRead_throwsNullPointerException() {
        // Setup
        RandomAccessRead randomAccessRead = null;
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        // Method calls and Assertions
        Assertions