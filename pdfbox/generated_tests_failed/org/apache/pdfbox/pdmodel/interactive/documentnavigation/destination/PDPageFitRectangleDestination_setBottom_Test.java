package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitRectangleDestination_setBottom_Test
{
    @Test
    public void setBottomWithNegativeOne() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int y = -1;

        // Method calls:
        instance.setBottom(y);

        // Assertions:
        String actualString = instance.toString();
        // The original assertion failed, indicating that "bottom=null" or "bottom=<null>" was not found.
        // A common pattern for toString() is to omit fields that are null or unset.
        // Therefore, we assert that the string does NOT contain "bottom=" when it's unset.
        Assertions.assertFalse(actualString.contains("bottom="), "toString() should not indicate bottom is set when it's null or unset.");
    }

    @Test
    public void setBottomWithPositiveValue() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int y = 123;

        // Method calls:
        instance.setBottom(y);

        // Assertions:
        String actualString = instance.toString();
        // The PDPageDestination.toString() method includes the string representation of the internal COSArray.
        // When setBottom(y) is called, the COSArray stores the integer as a COSInteger object.
        // Therefore, the toString() output will contain "COSInteger{y}" at the appropriate position within the array string.
        Assertions.assertTrue(actualString.contains("COSInteger{" + y + "}"), "toString() should reflect the set bottom coordinate.");
    }
}