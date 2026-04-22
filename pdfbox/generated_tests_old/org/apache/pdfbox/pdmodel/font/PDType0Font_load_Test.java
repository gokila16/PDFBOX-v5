package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessFile; // This will be removed
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

public class PDType0Font_load_Test {

    private PDDocument pdfDocument;
    private RandomAccessRead randomAccessRead;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a new PDF document for testing
        pdfDocument = new PDDocument();
        // Prepare a TrueType font file for testing
        File fontFile = new File("path/to/your/font.ttf"); // Replace with a valid font file path
        randomAccessRead = new RandomAccessFile(fontFile); // This line will be modified
    }

    @AfterEach
    public void tearDown() throws IOException {
        // Close the RandomAccessRead and PDF document after each test
        if (randomAccessRead != null) {
            randomAccessRead.close();
        }
        if (pdfDocument != null) {
            pdfDocument.close();
        }
    }

    @Test
    public void testLoadFontSuccessfully() throws IOException {
        // Given
        boolean embedSubset = true;
        boolean vertical = false;

        // When
        PDType0Font loadedFont = PDType0Font.load(pdfDocument, randomAccessRead, embedSubset, vertical);

        // Then
        assertNotNull(loadedFont, "The loaded font should not be null.");
        assertTrue(loadedFont.getFontDescriptor() != null, "The font descriptor should not be null.");
        // Removed the check for getFontName() since it does not exist
    }
}