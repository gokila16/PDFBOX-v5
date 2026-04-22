package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_setCropBox_Test {

    @Test
    public void setCropBox_validRectangle() throws IOException {
        PDRectangle cropBox = new PDRectangle(0, 0, 100, 100);
        PDPage page = new PDPage();
        page.setCropBox(cropBox);
        Assertions.assertEquals(cropBox.createRetranslatedRectangle(), page.getCOSObject().getItem(COSName.CROP_BOX));
    }

    @Test
    public void setCropBox_null() throws IOException {
        PDPage page = new PDPage();
        page.setCropBox((PDRectangle) null);
        Assertions.assertNull(page.getCOSObject().getItem(COSName.CROP_BOX));
    }

    @Test
    public void setCropBox_emptyRectangle() throws IOException {
        PDRectangle cropBox = new PDRectangle(0, 0, 0, 0);
        PDPage page = new PDPage();
        page.setCropBox(cropBox);
        Assertions.assertEquals(cropBox.createRetranslatedRectangle(), page.getCOSObject().getItem(COSName.CROP_BOX));
    }
}