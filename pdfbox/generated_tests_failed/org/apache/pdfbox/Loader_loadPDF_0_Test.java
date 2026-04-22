package org.apache.pdfbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import java.nio.file.Files;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;

public class Loader_loadPDF_0_Test
{
    @Test
    void loadPDF_validUnencryptedDocument_returnsPDDocument() throws IOException, URISyntaxException
    {
        // Setup:
        byte[] input = Files.readAllBytes(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()).toPath());
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (initialOffset) -> new RandomAccessReadBuffer(new byte[0]); // Corrected line

        // Method calls:
        PDDocument document = Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction);

        // Assertions:
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    void loadPDF_emptyInput_throwsIOException()
    {
        // Setup:
        byte[] input = new byte[0];
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (initialOffset) -> new RandomAccessReadBuffer(new byte[0]); // Corrected line

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
    }

    @Test
    void loadPDF_corruptInput_throwsIOException()
    {
        // Setup:
        byte[] input = new byte[] { 0x25, };
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;
        StreamCacheCreateFunction streamCacheCreateFunction = (initialOffset) -> new RandomAccessReadBuffer(new byte[0]); // Corrected line

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(input, password, keyStore, alias, streamCacheCreateFunction));
    }
}