package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType2_getBoundingBox_Test {

    @Test
    public void getBoundingBoxReturnsBoundingBoxWhenFontBBoxIsNull() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        BoundingBox boundingBox = instance.getBoundingBox();
        Assertions.assertNotNull(boundingBox);
    }

    @Test
    public void getBoundingBoxReturnsSameBoundingBoxOnSubsequentCalls() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        BoundingBox firstBoundingBox = instance.getBoundingBox();
        BoundingBox secondBoundingBox = instance.getBoundingBox();
        Assertions.assertSame(firstBoundingBox, secondBoundingBox);
    }

    @Test
    public void getBoundingBoxThrowsIOExceptionWhenGenerateBoundingBoxFails() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        // TODO: Simulate failure in generateBoundingBox() method
        Assertions.assertThrows(IOException.class, () -> instance.getBoundingBox());
    }
}