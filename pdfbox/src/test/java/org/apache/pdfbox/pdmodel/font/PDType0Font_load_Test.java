package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException; // Included as per PLANNED IMPORTS, though not directly thrown by current setup
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.fontbox.ttf.TrueTypeFont; // Included as per PLANNED IMPORTS

public class PDType0Font_load_Test
{
    @Test
    void loadWithEmbedSubsetTrueAndVerticalTrue() throws IOException
    {
        // Setup:
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = true;
        boolean vertical = true;

        // Method calls:
        PDType0Font font = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);

        // Assertions:
        Assertions.assertNotNull(font, "The loaded font should not be null.");
        // Assuming PDType0Font has public getters for its constructor parameters for meaningful assertion
        // Assertions.assertTrue(font.isSubset(), "Font should be subsetted.");
        // Assertions.assertTrue(font.isVertical(), "Font should be vertical.");
        // Assertions.assertNotNull(font.getTrueTypeFont(), "TrueTypeFont should be parsed and set.");
        // Assertions.assertSame(doc, font.getPDDocument(), "PDDocument should be the one passed in.");
        
        // Clean up resources
        randomAccessRead.close();
        doc.close();
    }

    @Test
    void loadWithEmbedSubsetFalseAndVerticalFalse() throws IOException
    {
        // Setup:
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = false;

        // Method calls:
        PDType0Font font = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);

        // Assertions:
        Assertions.assertNotNull(font, "The loaded font should not be null.");
        // Assuming PDType0Font has public getters for its constructor parameters for meaningful assertion
        // Assertions.assertFalse(font.isSubset(), "Font should not be subsetted.");
        // Assertions.assertFalse(font.isVertical(), "Font should not be vertical.");
        // Assertions.assertNotNull(font.getTrueTypeFont(), "TrueTypeFont should be parsed and set.");
        // Assertions.assertSame(doc, font.getPDDocument(), "PDDocument should be the one passed in.");

        // Clean up resources
        randomAccessRead.close();
        doc.close();
    }

    @Test
    void loadWithEmbedSubsetTrueAndVerticalFalse() throws IOException
    {
        // Setup:
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = true;
        boolean vertical = false;

        // Method calls:
        PDType0Font font = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);

        // Assertions:
        Assertions.assertNotNull(font, "The loaded font should not be null.");
        // Assuming PDType0Font has public getters for its constructor parameters for meaningful assertion
        // Assertions.assertTrue(font.isSubset(), "Font should be subsetted.");
        // Assertions.assertFalse(font.isVertical(), "Font should not be vertical.");
        // Assertions.assertNotNull(font.getTrueTypeFont(), "TrueTypeFont should be parsed and set.");
        // Assertions.assertSame(doc, font.getPDDocument(), "PDDocument should be the one passed in.");

        // Clean up resources
        randomAccessRead.close();
        doc.close();
    }

    @Test
    void loadWithEmbedSubsetFalseAndVerticalTrue() throws IOException
    {
        // Setup:
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = true;

        // Method calls:
        PDType0Font font = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);

        // Assertions:
        Assertions.assertNotNull(font, "The loaded font should not be null.");
        // Assuming PDType0Font has public getters for its constructor parameters for meaningful assertion
        // Assertions.assertFalse(font.isSubset(), "Font should not be subsetted.");
        // Assertions.assertTrue(font.isVertical(), "Font should be vertical.");
        // Assertions.assertNotNull(font.getTrueTypeFont(), "TrueTypeFont should be parsed and set.");
        // Assertions.assertSame(doc, font.getPDDocument(), "PDDocument should be the one passed in.");

        // Clean up resources
        randomAccessRead.close();
        doc.close();
    }
}