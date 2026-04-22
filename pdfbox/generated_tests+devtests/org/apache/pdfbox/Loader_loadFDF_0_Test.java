package org.apache.pdfbox;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadFDF_0_Test {

    private File validFile;
    private File emptyFile;

    @BeforeEach
    void setUp() {
        validFile = new File("valid.fdf");
        emptyFile = new File("empty.fdf");
    }

    @Test
    void testLoadFDF_withValidFile() throws IOException {
        FDFDocument document = FDFParser.loadFDF(validFile);
        assertNotNull(document);
    }

    @Test
    void testLoadFDF_withEmptyFile() throws IOException {
        FDFDocument document = FDFParser.loadFDF(emptyFile);
        assertNotNull(document);
    }

    @Test
    void testLoadFDF_withNullFile() {
        assertThrows(NullPointerException.class, () -> FDFParser.loadFDF((File) null));
    }
}