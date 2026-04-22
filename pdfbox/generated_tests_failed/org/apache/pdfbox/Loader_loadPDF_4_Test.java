package org.apache.pdfbox;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Loader_loadPDF_4_Test // Renamed class as per strict constraint
{
    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException
    {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = (String) null; // Cast null as per strict constraint
        InputStream keyStore = (InputStream) null; // Cast null as per strict constraint
        String alias = (String) null; // Cast null as per strict constraint
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per strict constraint

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);

        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_encryptedDocumentCorrectPassword_returnsPDDocument() throws IOException
    {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-40bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "userpassword"; // Corrected password from "test" to "userpassword"
        InputStream keyStore = (InputStream) null; // Cast null as per strict constraint
        String alias = (String) null; // Cast null as per strict constraint
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per strict constraint

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);

        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_nullRandomAccessRead_throwsNullPointerException()
    {
        RandomAccessRead randomAccessRead = (RandomAccessRead) null; // Cast null as per strict constraint
        String password = (String) null; // Cast null as per strict constraint
        InputStream keyStore = (InputStream) null; // Cast null as per strict constraint
        String alias = (String) null; // Cast null as per strict constraint
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per strict constraint

        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
    }

    @Test
    void loadPDF_malformedPDF_throwsIOException() throws IOException
    {
        File tempPdfFile = (File) null; // Cast null as per strict constraint
        InputStream _is_randomAccessRead = (InputStream) null; // Cast null as per strict constraint
        RandomAccessReadBuffer randomAccessRead = (RandomAccessReadBuffer) null; // Cast null as per strict constraint
        try
        {
            tempPdfFile = File.createTempFile("malformed", ".pdf");
            _is_randomAccessRead = new FileInputStream(tempPdfFile);
            randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = (String) null; // Cast null as per strict constraint
            InputStream keyStore = (InputStream) null; // Cast null as per strict constraint
            String alias = (String) null; // Cast null as per strict constraint
            StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per strict constraint

            // Fix for "local variables referenced from a lambda expression must be final or effectively final"
            // The variable 'randomAccessRead' is initialized to null and then reassigned, making it not effectively final.
            // Introduce a new effectively final variable for the lambda.
            final RandomAccessReadBuffer finalRandomAccessRead = randomAccessRead;
            Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(finalRandomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        }
        finally
        {
            if (_is_randomAccessRead != null)
            {
                _is_randomAccessRead.close();
            }
            if (randomAccessRead != null)
            {
                randomAccessRead.close();
            }
            if (tempPdfFile != null)
            {
                tempPdfFile.delete();
            }
        }
    }

    @Test
    void loadPDF_encryptedDocumentWrongPassword_throwsInvalidPasswordException() throws IOException
    {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/encryption/PasswordSample-40bit.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrong_password";
        InputStream keyStore = (InputStream) null; // Cast null as per strict constraint
        String alias = (String) null; // Cast null as per strict constraint
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per strict constraint

        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction));
        
        // Close the RandomAccessReadBuffer to release resources
        try {
            randomAccessRead.close();
        } catch (IOException e) {
            // Log or handle the exception if necessary, but it shouldn't prevent the test from passing
            System.err.println("Error closing RandomAccessReadBuffer: " + e.getMessage());
        }
    }
}