package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PDAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    void setCaptionVerticalOffset_initialCall_createsNewArray() throws Exception {
        // Scenario: Verifies that when the 'CO' entry is initially absent, the method creates a new COSArray with the correct initial values and sets it.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 10.5f;

        // Method calls:
        instance.setCaptionVerticalOffset(offset);

        // Assertions:
        COSArray result = (COSArray) instance.getCOSObject().getItem(COSName.CO);
        assertNotNull(result);
        float[] expected = {0.0f, 10.5f};
        assertArrayEquals(expected, result.toFloatArray(), 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_existingArray_updatesSecondElement() throws Exception {
        // Scenario: Verifies that when the 'CO' entry already exists as a COSArray with at least two elements, the method updates only the second element.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray initialArray = new COSArray();
        // Corrected: Replaced setFloatArray with individual add calls to avoid the reported wrong argument count.
        initialArray.add(new COSFloat(0.0f));
        initialArray.add(new COSFloat(5.0f));
        instance.getCOSObject().setItem(COSName.CO, initialArray);
        float offset = 20.0f;

        // Method calls:
        instance.setCaptionVerticalOffset(offset);

        // Assertions:
        COSArray result = (COSArray) instance.getCOSObject().getItem(COSName.CO);
        assertSame(initialArray, result);
        float[] expected = {0.0f, 20.0f};
        assertArrayEquals(expected, result.toFloatArray(), 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_existingArrayTooSmall_throwsIndexOutOfBoundsException() {
        // Scenario: Verifies that if the 'CO' entry exists as a COSArray but has fewer than two elements, attempting to set the second element throws an IndexOutOfBoundsException.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray initialArray = new COSArray();
        // Corrected: Replaced setFloatArray with individual add calls to avoid the reported wrong argument count.
        initialArray.add(new COSFloat(1.0f)); // Array with only one element
        instance.getCOSObject().setItem(COSName.CO, initialArray);
        float offset = 15.0f;

        // Method calls:
        assertThrows(IndexOutOfBoundsException.class, () -> instance.setCaptionVerticalOffset(offset));
        // Assertions:
        // Exception is asserted by assertThrows
    }
}