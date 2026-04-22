package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.util.BoundingBox;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getBoundingBox_Test {

    @Test
    public void getBoundingBox_happyPath() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(cosDictionary);
        BoundingBox boundingBox = instance.getBoundingBox();
        Assertions.assertNotNull(boundingBox);
    }

    @Test
    public void getBoundingBox_alreadyInitialized() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(cosDictionary);
        BoundingBox initialBoundingBox = instance.getBoundingBox();
        BoundingBox secondBoundingBox = instance.getBoundingBox();
        Assertions.assertSame(initialBoundingBox, secondBoundingBox);
    }

    @Test
    public void getBoundingBox_ioException() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        Assertions.assertThrows(IOException.class, () -> instance.getBoundingBox());
    }
}