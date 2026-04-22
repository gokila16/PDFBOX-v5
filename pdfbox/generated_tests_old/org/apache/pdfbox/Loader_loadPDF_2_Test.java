package org.apache.pdfbox;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Loader_loadPDF_2_Test {
    private RandomAccessRead randomAccessRead;

    @BeforeEach
    void setUp() throws IOException {
        File pdfFile = new File("path/to/sample.pdf");
        randomAccessRead = new RandomAccessReadBufferedFile(pdfFile);
    }

    @Test
    void testLoadPDFWithValidPassword() throws IOException {
        PDDocument document = PDDocument.load(randomAccessRead, "validPassword");
        assertNotNull(document);
        assertEquals(1, document.getNumberOfPages());
        document.close();
    }

    @Test
    void testLoadPDFWithInvalidPassword() {
        assertThrows(InvalidPasswordException.class, () -> {
            PDDocument.load(randomAccessRead, "invalidPassword");
        });
    }

    @Test
    void testLoadPDFWithNullInput() {
        assertThrows(IOException.class, () -> {
            PDDocument.load(null, "password");
        });
    }
}