package org.apache.pdfbox;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Loader_loadPDF_2_Test {

    private RandomAccessReadBuffer randomAccessRead;

    @BeforeEach
    void setUp() throws IOException {
        File pdfFile = new File("path/to/sample.pdf");
        FileInputStream fileInputStream = new FileInputStream(pdfFile);
        randomAccessRead = new RandomAccessReadBuffer(fileInputStream);
    }

    @Test
    void testLoadPDF_withValidInput_shouldReturnPDDocument() throws IOException {
        PDDocument document = Loader.loadPDF(randomAccessRead, (String) null);
        assertNotNull(document);
    }

    @Test
    void testLoadPDF_withNullRandomAccessRead_shouldThrowIOException() {
        assertThrows(IOException.class, () -> {
            Loader.loadPDF((RandomAccessRead) null, (String) null);
        });
    }

    @Test
    void testLoadPDF_withInvalidPassword_shouldThrowInvalidPasswordException() {
        assertThrows(InvalidPasswordException.class, () -> {
            Loader.loadPDF(randomAccessRead, "wrongPassword");
        });
    }
}