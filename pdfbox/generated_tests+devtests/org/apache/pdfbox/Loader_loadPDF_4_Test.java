package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessStreamCache.StreamCacheCreateFunction;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadPDF_4_Test {

    private RandomAccessRead randomAccessRead;
    private String password;
    private InputStream keyStore;
    private String alias;
    private StreamCacheCreateFunction streamCacheCreateFunction;

    @BeforeEach
    void setUp() {
        randomAccessRead = new RandomAccessReadBuffer(); // Assuming a valid instance can be created
        password = "validPassword";
        keyStore = (InputStream) null; // Testing with null
        alias = "validAlias";
        streamCacheCreateFunction = (StreamCacheCreateFunction) null; // Testing with null
    }

    @Test
    void testLoadPDF_happyPath() throws IOException {
        PDDocument document = PDFParser.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        assertNotNull(document);
    }

    @Test
    void testLoadPDF_nullRandomAccessRead() {
        assertThrows(IOException.class, () -> {
            PDFParser.loadPDF((RandomAccessRead) null, password, keyStore, alias, streamCacheCreateFunction);
        });
    }

    @Test
    void testLoadPDF_emptyPassword() throws IOException {
        password = ""; // Edge case: empty password
        PDDocument document = PDFParser.loadPDF(randomAccessRead, password, keyStore, alias, streamCacheCreateFunction);
        assertNotNull(document);
    }
}