package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.fontbox.ttf.TTFParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_load_Test {

    @Test
    public void loadValidFontTest() throws IOException {
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = false;
        PDType0Font font = PDType0Font.load(doc, randomAccessRead, embedSubset, vertical);
        Assertions.assertNotNull(font, "Font should not be null after loading a valid font.");
    }

    @Test
    public void loadFontWithNullDocumentTest() throws Exception {
        PDDocument doc = null;
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = false;
        Assertions.assertThrows(NullPointerException.class, () -> PDType0Font.load((PDDocument) null, randomAccessRead, embedSubset, vertical));
    }

    @Test
    public void loadFontWithCorruptFileTest() throws IOException {
        PDDocument doc = new PDDocument();
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/filter/PDFBOX-1977.bin");
        RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        boolean embedSubset = false;
        boolean vertical = false;
        Assertions.assertThrows(IOException.class, () -> PDType0Font.load(doc, randomAccessRead, embedSubset, vertical));
    }
}