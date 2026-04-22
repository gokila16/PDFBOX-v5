package org.apache.pdfbox;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadFDF_0_Test {

    private File validFile;
    private File invalidFile;

    @BeforeEach
    void setUp() {
        validFile = new File("src/test/resources/valid.fdf");
        invalidFile = new File("src/test/resources/invalid.fdf");
    }

    @Test
    void testLoadFDF_validFile() throws IOException {
        FDFParser parser = new FDFParser(new RandomAccessReadBufferedFile(validFile));
        FDFDocument document = parser.parse();
        assertNotNull(document);
        assertNotNull(document.getCatalog());
        document.close();
    }

    @Test
    void testLoadFDF_invalidFile() {
        assertThrows(IOException.class, () -> {
            FDFParser parser = new FDFParser(new RandomAccessReadBufferedFile(invalidFile));
            parser.parse();
        });
    }

    @Test
    void testLoadFDF_nullFile() {
        assertThrows(IOException.class, () -> {
            FDFParser parser = new FDFParser(null);
            parser.parse();
        });
    }
}