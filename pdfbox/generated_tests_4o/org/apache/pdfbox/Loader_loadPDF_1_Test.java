package org.apache.pdfbox;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class Loader_loadPDF_1_Test {

    @Test
    public void loadPdfWithValidFile() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/cweb.pdf").toURI());
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip
        PDDocument document = Loader.loadPDF(new RandomAccessReadBufferedFile(file), password, keyStore, alias, streamCacheCreateFunction);
        assertNotNull(document);
        document.close();
    }

    @Test
    public void loadPdfWithIOException() throws IOException {
        File file = File.createTempFile("invalid", ".pdf"); // Simulate an invalid file
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip
        assertThrows(IOException.class, () -> Loader.loadPDF(new RandomAccessReadBufferedFile(file), password, keyStore, alias, streamCacheCreateFunction));
    }
}