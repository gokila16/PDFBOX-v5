package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PDPageXYZDestination_setTop_Test {

    @Test
    public void setTopWithNegativeOneY() throws Exception {
        // Setup:
        PDPageXYZDestination instance = new PDPageXYZDestination();
        int y = -1;

        // Method calls:
        instance.setTop(y);

        // Assertions:
        COSArray cosArray = instance.getCOSArray();
        assertEquals(5, cosArray.size());
        assertSame(COSNull.NULL, cosArray.getObject(3));
    }

    @Test
    public void setTopWithZeroY() throws Exception {
        // Setup:
        PDPageXYZDestination instance = new PDPageXYZDestination();
        int y = 0;

        // Method calls:
        instance.setTop(y);

        // Assertions:
        COSArray cosArray = instance.getCOSArray();
        assertEquals(5, cosArray.size());
        assertTrue(cosArray.getObject(3) instanceof COSInteger);
        assertEquals(0, ((COSInteger) cosArray.getObject(3)).intValue());
    }
}