package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.util.BoundingBox;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType3Font_getBoundingBox_Test {

    @Test
    public void getBoundingBoxReturnsGeneratedBoundingBox() throws Exception {
        PDType3Font instance = new PDType3Font(new COSDictionary());
        BoundingBox fontBBox = instance.getBoundingBox();
        Assertions.assertNotNull(fontBBox);
    }

    @Test
    public void getBoundingBoxReturnsCachedBoundingBox() throws Exception {
        PDType3Font instance = new PDType3Font(new COSDictionary());
        BoundingBox expectedBBox = instance.getBoundingBox(); // This will generate and cache the BoundingBox
        BoundingBox fontBBox = instance.getBoundingBox();
        Assertions.assertSame(expectedBBox, fontBBox);
    }

    @Test
    public void getBoundingBoxThrowsNullPointerException() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            PDType3Font instance = null;
            instance.getBoundingBox();
        });
    }
}