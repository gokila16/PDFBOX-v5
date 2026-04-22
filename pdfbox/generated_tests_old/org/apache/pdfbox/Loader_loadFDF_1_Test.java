package org.apache.pdfbox;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadFDF_1_Test {

    private InputStream validInputStream;
    private InputStream emptyInputStream;

    @BeforeEach
    void setUp() throws IOException {
        validInputStream = new FileInputStream(new File("src/test/resources/valid.fdf"));
        emptyInputStream = new FileInputStream(new File("src/test/resources/empty.fdf"));
    }

    @Test
    void testLoadFDF_withValidInputStream() throws IOException {
        FDFDocument document = new FDFParser(new RandomAccessReadBuffer(validInputStream)).parse();
        assertNotNull(document);
        assertNotNull(document.getCatalog());
        document.close();
    }

    @Test
    void testLoadFDF_withEmptyInputStream() {
        assertThrows(IOException.class, () -> {
            new FDFParser(new RandomAccessReadBuffer(emptyInputStream)).parse();
        });
    }

    @Test
    void testLoadFDF_withNullInputStream() {
        assertThrows(IOException.class, () -> {
            new FDFParser(new RandomAccessReadBuffer(null)).parse();
        });
    }
}