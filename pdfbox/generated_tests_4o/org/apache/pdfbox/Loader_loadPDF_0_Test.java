package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;
import java.io.File;

public class Loader_loadPDF_0_Test {

    @Test
    public void loadPdfSuccessfully() throws IOException, URISyntaxException {
        byte[] input = new byte[0];
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip

        File pdfFile = new File(getClass().getClassLoader().getResource("input/cweb.pdf").toURI());
        input = IOUtils.toByteArray(getClass().getClassLoader().getResourceAsStream("input/cweb.pdf"));

        RandomAccessReadBuffer source = new RandomAccessReadBuffer(input);
        PDFParser parser = new PDFParser(source, password, keyStore, alias, streamCacheCreateFunction);
        PDDocument document = parser.parse();
        
        Assertions.assertNotNull(document);
    }

    @Test
    public void loadPdfWithIOException() throws URISyntaxException {
        byte[] input = new byte[0];
        String password = "test";
        InputStream keyStore = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        String alias = "test";
        StreamCacheCreateFunction streamCacheCreateFunction = null; // StreamCacheCreateFunction — skip

        Assertions.assertThrows(IOException.class, () -> {
            RandomAccessReadBuffer source = new RandomAccessReadBuffer(input);
            PDFParser parser = new PDFParser(source, password, keyStore, alias, streamCacheCreateFunction);
            parser.parse();
        });
    }
}