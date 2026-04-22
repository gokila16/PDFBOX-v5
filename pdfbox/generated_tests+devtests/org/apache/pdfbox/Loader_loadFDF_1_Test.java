package org.apache.pdfbox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadFDF_1_Test {

    private InputStream validInputStream;
    private InputStream emptyInputStream;

    @BeforeEach
    void setUp() {
        validInputStream = new ByteArrayInputStream("<< /FDF << /Fields [] >> >>".getBytes());
        emptyInputStream = new ByteArrayInputStream(new byte[0]);
    }

    @Test
    void testLoadFDF_withValidInputStream() throws IOException {
        FDFDocument document = Loader.loadFDF(validInputStream);
        assertNotNull(document);
    }

    @Test
    void testLoadFDF_withEmptyInputStream() {
        assertThrows(IOException.class, () -> {
            Loader.loadFDF(emptyInputStream);
        });
    }

    @Test
    void testLoadFDF_withNullInputStream() {
        assertThrows(IOException.class, () -> {
            Loader.loadFDF((InputStream) null);
        });
    }
}