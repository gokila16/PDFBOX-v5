package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream; // Added import for ByteArrayInputStream
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDType0Font_load_Test
{
    @Test
    void loadValidTtfFontSuccessfully() throws IOException
    {
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = true;
        boolean vertical = false;
        PDType0Font resultFont = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);
        doc.close();
        randomAccessRead.close();
        _is_randomAccessRead.close();
        Assertions.assertNotNull(resultFont);
    }

    @Test
    void loadInvalidFontStreamThrowsIOException() throws IOException
    {
        PDDocument doc = new PDDocument();
        // The original line caused a NullPointerException because "cweb.pdf" was not found
        // on the classpath, making _is_randomAccessRead null.
        // To test for IOException with an invalid font stream, we provide a non-null
        // but empty/invalid InputStream.
        InputStream _is_randomAccessRead = new ByteArrayInputStream(new byte[0]); // Corrected line
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = false;
        Assertions.assertThrows(IOException.class, () -> PDType0Font.load(doc, randomAccessRead, embedSubset, vertical));
        doc.close();
        randomAccessRead.close();
        _is_randomAccessRead.close();
    }
}