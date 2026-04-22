package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getRotation_Test {

    @Test
    public void testGetRotationValidAngle() throws IOException {
        COSNumber cosNumber = COSNumber.get("90");
        PDPage page = new PDPage();
        PDPageTree pageTree = new PDPageTree();
        pageTree.add(page);
        page.getCOSObject().setItem(COSName.ROTATE, cosNumber);
        Assertions.assertEquals(90, page.getRotation());
    }

    @Test
    public void testGetRotationInvalidAngle() throws IOException {
        COSNumber cosNumber = COSNumber.get("45");
        PDPage page = new PDPage();
        PDPageTree pageTree = new PDPageTree();
        pageTree.add(page);
        page.getCOSObject().setItem(COSName.ROTATE, cosNumber);
        Assertions.assertEquals(0, page.getRotation());
    }

    @Test
    public void testGetRotationNoRotationSet() throws IOException {
        PDPage page = new PDPage();
        Assertions.assertEquals(0, page.getRotation());
    }
}