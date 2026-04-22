package org.apache.pdfbox;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.Loader; // Added import for the Loader class

public class Loader_loadPDF_1_Test // Corrected class name as per constraint 1
{
    @Test
    void loadPDF_validFile_noEncryption_returnsDocument() throws IOException, URISyntaxException
    {
        // Setup:
        File file = new File(getClass().getClassLoader().getResource("input/cweb.pdf").toURI());
        String password = (String) null; // Cast null as per constraint 7
        InputStream keyStore = (InputStream) null; // Cast null as per constraint 7
        String alias = (String) null; // Cast null as per constraint 7
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per constraint 7

        // Method calls:
        PDDocument document = Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction);
        
        // Assertions:
        Assertions.assertNotNull(document);
        Assertions.assertDoesNotThrow(() -> document.close());
    }

    @Test
    void loadPDF_nonExistentFile_throwsIOException()
    {
        // Setup:
        File file = new File("nonExistentFile_" + System.nanoTime() + ".pdf");
        String password = (String) null; // Cast null as per constraint 7
        InputStream keyStore = (InputStream) null; // Cast null as per constraint 7
        String alias = (String) null; // Cast null as per constraint 7
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per constraint 7

        // Assertions:
        // Method calls are wrapped in the assertThrows lambda
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));
    }

    @Test
    void loadPDF_corruptFile_throwsIOExceptionFromLoader() throws IOException
    {
        // Setup:
        File tempFile = File.createTempFile("corrupt", ".pdf");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) { fos.write("This is not a PDF file content.".getBytes()); }
        tempFile.deleteOnExit();
        File file = tempFile;
        String password = (String) null; // Cast null as per constraint 7
        InputStream keyStore = (InputStream) null; // Cast null as per constraint 7
        String alias = (String) null; // Cast null as per constraint 7
        StreamCacheCreateFunction streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Cast null as per constraint 7

        // Assertions:
        // Method calls are wrapped in the assertThrows lambda
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(file, password, keyStore, alias, streamCacheCreateFunction));
    }
}