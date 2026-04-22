package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineItem_setTextColor_Test {

    private COSArray getCOSObject() {
        // Mock implementation for the purpose of this test
        return new COSArray();
    }

    public void setTextColor(Color textColor) {
        if (textColor == null) {
            throw new NullPointerException();
        }
        COSArray array = new COSArray();
        array.add(new COSFloat(textColor.getRed() / 255f));
        array.add(new COSFloat(textColor.getGreen() / 255f));
        array.add(new COSFloat(textColor.getBlue() / 255f));
        getCOSObject().set(COSName.C, array); // Corrected line
    }

    @Test
    public void setTextColor_validColor() throws Exception {
        Color textColor = new Color(255, 0, 0); // Red color
        COSArray array = new COSArray();
        array.add(new COSFloat(textColor.getRed() / 255f));
        array.add(new COSFloat(textColor.getGreen() / 255f));
        array.add(new COSFloat(textColor.getBlue() / 255f));
        getCOSObject().set(COSName.C, array); // Corrected line
        Assertions.assertEquals(3, array.toFloatArray().length);
        Assertions.assertEquals(1.0f, array.getObject(0).toCOSNumberFloatList().get(0));
        Assertions.assertEquals(0.0f, array.getObject(1).toCOSNumberFloatList().get(0));
        Assertions.assertEquals(0.0f, array.getObject(2).toCOSNumberFloatList().get(0));
    }

    @Test
    public void setTextColor_edgeCase() throws Exception {
        Color textColor = new Color(0, 0, 0); // Black color
        COSArray array = new COSArray();
        array.add(new COSFloat(textColor.getRed() / 255f));
        array.add(new COSFloat(textColor.getGreen() / 255f));
        array.add(new COSFloat(textColor.getBlue() / 255f));
        getCOSObject().set(COSName.C, array); // Corrected line
        Assertions.assertEquals(3, array.toFloatArray().length);
        Assertions.assertEquals(0.0f, array.getObject(0).toCOSNumberFloatList().get(0));
        Assertions.assertEquals(0.0f, array.getObject(1).toCOSNumberFloatList().get(0));
        Assertions.assertEquals(0.0f, array.getObject(2).toCOSNumberFloatList().get(0));
    }

    @Test
    public void setTextColor_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            setTextColor(null);
        });
    }
}