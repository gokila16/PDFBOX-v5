package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Loader_loadPDF_3_Test {

    @Test
    public void loadPdfWithPassword() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "test";
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias);
        assertNotNull(document);
        document.close();
    }

    @Test
    public void loadPdfWithKeyStoreAndAlias() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = (String) null;
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias);
        assertNotNull(document);
        document.close();
    }

    @Test
    public void loadPdfWithoutDecryption() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = (String) null;
        InputStream keyStore = (InputStream) null;
        String alias = (String) null;

        PDDocument document = Loader.loadPDF(randomAccessRead, password, keyStore, alias);
        assertNotNull(document);
        document.close();
    }

    @Test
    public void loadPdfThrowsIOException() throws Exception {
        InputStream _is_randomAccessRead = (InputStream) null; // Simulate non-existent file
        assertThrows(IOException.class, () -> {
            RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
            String password = (String) null;
            InputStream keyStore = (InputStream) null;
            String alias = (String) null;

            Loader.loadPDF(randomAccessRead, password, keyStore, alias);
        });
    }
}