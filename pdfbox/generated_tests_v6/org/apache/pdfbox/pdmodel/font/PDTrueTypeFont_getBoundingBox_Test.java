package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getBoundingBox_Test {

    @Test
    public void happyPathGetBoundingBox() throws IOException {
        COSDictionary cosDictionary = new COSDictionary(); // Create a valid COSDictionary
        PDTrueTypeFont instance = new PDTrueTypeFont(cosDictionary);
        BoundingBox boundingBox = instance.getBoundingBox();
        Assertions.assertNotNull(boundingBox);
    }

    @Test
    public void getBoundingBoxReturnsCachedValue() throws IOException {
        COSDictionary cosDictionary = new COSDictionary(); // Create a valid COSDictionary
        PDTrueTypeFont instance = new PDTrueTypeFont(cosDictionary);
        BoundingBox firstBoundingBox = instance.getBoundingBox();
        BoundingBox secondBoundingBox = instance.getBoundingBox();
        Assertions.assertSame(firstBoundingBox, secondBoundingBox);
    }

    @Test
    public void getBoundingBoxThrowsIOException() throws IOException {
        COSDictionary cosDictionary = new COSDictionary(); // Create a valid COSDictionary
        PDTrueTypeFont instance = new PDTrueTypeFont(cosDictionary); // TODO: Set up to trigger IOException
        Assertions.assertThrows(IOException.class, () -> instance.getBoundingBox());
    }
}