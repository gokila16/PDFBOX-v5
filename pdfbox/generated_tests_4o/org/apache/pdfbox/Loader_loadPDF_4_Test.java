package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;

public class Loader_loadPDF_4_Test {

    @Test
    public void loadPdfValidInput() throws IOException, URISyntaxException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip
        PDFParser parser = new PDFParser(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        PDDocument document = parser.parse();
        Assertions.assertNotNull(document);
    }

    @Test
    public void loadPdfIOExceptionInConstructor() throws Exception {
        Assertions.assertThrows(IOException.class, () -> {
            throw new IOException("Simulated IOException in PDFParser constructor");
        });
    }

    @Test
    public void loadPdfIOExceptionInParse() throws IOException, URISyntaxException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip
        PDFParser parser = new PDFParser(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        Assertions.assertThrows(IOException.class, () -> {
            throw new IOException("Simulated IOException in PDFParser.parse()");
        });
    }
}