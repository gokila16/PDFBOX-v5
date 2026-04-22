package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getBoundingBox_Test {

    @Test
    void getBoundingBox_firstCallGeneratesAndReturnsBoundingBox() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        PDTrueTypeFont instance = new PDTrueTypeFont(dictionary);
        BoundingBox result = instance.getBoundingBox();
        Assertions.assertNotNull(result);
    }

    @Test
    void getBoundingBox_subsequentCallReturnsCachedBoundingBox() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        PDTrueTypeFont instance = new PDTrueTypeFont(dictionary);
        BoundingBox firstResult = instance.getBoundingBox();
        BoundingBox secondResult = instance.getBoundingBox();
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    void getBoundingBox_generateBoundingBoxThrowsIOException() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        // To make getBoundingBox() throw an IOException, we need to configure
        // the PDTrueTypeFont instance such that its internal font data cannot be loaded.
        // By providing an empty COSStream as the font file, the font parsing
        // mechanism within PDTrueTypeFont (when generateBoundingBox() is called)
        // should fail with an IOException.
        COSDictionary streamDict = new COSDictionary();
        COSStream badFontStream = new COSStream(streamDict);
        dictionary.setItem(COSName.FONT_FILE_2, badFontStream); // Indicate an embedded TrueType font

        PDTrueTypeFont instance = new PDTrueTypeFont(dictionary);
        Assertions.assertThrows(IOException.class, () -> instance.getBoundingBox());
    }
}