package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger; // Added import for COSInteger

public class PDPageFitWidthDestination_setTop_Test {

    @Test
    public void setTop_yIsNegativeOne_setsNullAtIndexTwo() throws Exception {
        // Setup:
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        int y = -1;

        // Method calls:
        instance.setTop(y);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        Assertions.assertEquals(null, cosArray.get(2));
        Assertions.assertEquals(3, cosArray.size());
    }

    @Test
    public void setTop_yIsNotNegativeOne_setsYValueAtIndexTwo() throws Exception {
        // Setup:
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        int y = 123;

        // Method calls:
        instance.setTop(y);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        COSBase cosBaseAtIndex2 = cosArray.get(2);
        // The COSBase object at index 2 is expected to be a COSInteger when y is not -1.
        // We need to cast it to COSInteger to call intValue().
        Assertions.assertEquals(y, ((COSInteger) cosBaseAtIndex2).intValue());
        Assertions.assertEquals(3, cosArray.size());
    }
}