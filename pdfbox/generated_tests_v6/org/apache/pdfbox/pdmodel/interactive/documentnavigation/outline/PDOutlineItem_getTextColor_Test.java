package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineItem_getTextColor_Test {

    @Test
    public void getTextColorReturnsDefaultBlackColor() throws IOException {
        PDStructureElement structureElement = new PDStructureElement(new COSArray());
        PDColor textColor = structureElement.getTextColor();
        Assertions.assertArrayEquals(new float[]{0, 0, 0}, textColor.getComponents());
    }

    @Test
    public void getTextColorReturnsSetColor() throws IOException {
        PDStructureElement structureElement = new PDStructureElement(new COSArray());
        COSArray colorArray = new COSArray();
        colorArray.growToSize(3, new COSFloat(1)); // Set color to white (1, 1, 1)
        structureElement.getCOSObject().setItem(COSName.C, colorArray);
        PDColor textColor = structureElement.getTextColor();
        Assertions.assertArrayEquals(new float[]{1, 1, 1}, textColor.getComponents());
    }

    @Test
    public void getTextColorNeverReturnsNull() throws IOException {
        PDStructureElement structureElement = new PDStructureElement(new COSArray());
        PDColor textColor = structureElement.getTextColor();
        Assertions.assertNotNull(textColor);
    }
}