package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PageDrawer_endMarkedContentSequence_Test
{
    @Test
    public void endMarkedContentSequenceDecrementsCountWhenPositive() throws Exception
    {
        // Setup
        // The 'null' argument for the PageDrawer constructor should be cast to its expected type
        // to avoid potential ambiguity, as per constraint 7.
        // Assuming PageDrawerParameters is a class in the same package or implicitly available.
        // Root cause: PageDrawerParameters is an inner static class of PageDrawer,
        // so it must be referenced as PageDrawer.PageDrawerParameters.
        PageDrawer instance = new PageDrawer((PageDrawer.PageDrawerParameters) null);
        COSName tag = COSName.getPDFName("TestTag");
        COSDictionary properties = new COSDictionary();
        instance.beginMarkedContentSequence(tag, properties); // nestedHiddenOCGCount becomes 1
        assertTrue(instance.isMarkedContentSequenceHidden()); // Pre-condition check

        // Method calls
        instance.endMarkedContentSequence();

        // Assertions
        assertFalse(instance.isMarkedContentSequenceHidden()); // Verifies nestedHiddenOCGCount is now 0
    }

    @Test
    public void endMarkedContentSequenceDoesNothingWhenZero() throws Exception
    {
        // Setup
        // The 'null' argument for the PageDrawer constructor should be cast to its expected type
        // to avoid potential ambiguity, as per constraint 7.
        // Assuming PageDrawerParameters is a class in the same package or implicitly available.
        // Root cause: PageDrawerParameters is an inner static class of PageDrawer,
        // so it must be referenced as PageDrawer.PageDrawerParameters.
        PageDrawer instance = new PageDrawer((PageDrawer.PageDrawerParameters) null); // nestedHiddenOCGCount is 0 by default
        assertFalse(instance.isMarkedContentSequenceHidden()); // Pre-condition check

        // Method calls
        instance.endMarkedContentSequence();

        // Assertions
        assertFalse(instance.isMarkedContentSequenceHidden()); // Verifies nestedHiddenOCGCount is still 0
    }
}