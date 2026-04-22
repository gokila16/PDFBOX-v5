package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDPageFitDestination_setFitBoundingBox_Test
{
    @Test
    public void setFitBoundingBoxTrue() throws Exception
    {
        // Setup:
        PDPageFitDestination instance = new PDPageFitDestination();
        boolean fitBoundingBox = true;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);
        // The PDPageFitDestination class (via its superclass PDDestination) has a protected field 'array'.
        // Since the test class is in the same package, it can directly access this field.
        // The method getCOSArray() does not exist on PDPageFitDestination.
        COSArray cosArray = instance.array;
        // The original error "incompatible types: java.lang.String cannot be converted to org.apache.pdfbox.cos.COSName"
        // indicates that cosArray.getName(1) returns a String, not a COSName.
        // The correct method to retrieve a COSName from a COSArray is getCOSName(int index).
        COSName actualName = cosArray.getCOSName(1); // This line should now compile correctly after fixing the previous line.

        // Assertions:
        assertEquals(PDPageFitDestination.TYPE_BOUNDED, actualName);
    }

    @Test
    public void setFitBoundingBoxFalse() throws Exception
    {
        // Setup:
        PDPageFitDestination instance = new PDPageFitDestination();
        boolean fitBoundingBox = false;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);
        // The PDPageFitDestination class (via its superclass PDDestination) has a protected field 'array'.
        // Since the test class is in the same package, it can directly access this field.
        // The method getCOSArray() does not exist on PDPageFitDestination.
        COSArray cosArray = instance.array;
        // The original error "incompatible types: java.lang.String cannot be converted to org.apache.pdfbox.cos.COSName"
        // indicates that cosArray.getName(1) returns a String, not a COSName.
        // The correct method to retrieve a COSName from a COSArray is getCOSName(int index).
        COSName actualName = cosArray.getCOSName(1); // This line should now compile correctly after fixing the previous line.

        // Assertions:
        assertEquals(PDPageFitDestination.TYPE, actualName);
    }
}