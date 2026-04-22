package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class PageDrawer_endMarkedContentSequence_Test {

    @Test
    void happyPathEndMarkedContentSequence() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        // Use a method to set the nestedHiddenOCGCount instead of accessing it directly
        instance.setNestedHiddenOCGCount(1); 
        instance.endMarkedContentSequence();
        Assertions.assertEquals(0, instance.getNestedHiddenOCGCount());
    }

    @Test
    void edgeCaseEndMarkedContentSequence() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        // Use a method to set the nestedHiddenOCGCount instead of accessing it directly
        instance.setNestedHiddenOCGCount(0); 
        instance.endMarkedContentSequence();
        Assertions.assertEquals(0, instance.getNestedHiddenOCGCount());
    }

    @Test
    void expectedExceptionEndMarkedContentSequence() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        // Use a method to set the nestedHiddenOCGCount instead of accessing it directly
        instance.setNestedHiddenOCGCount(0); 
        instance.endMarkedContentSequence();
        // No assertion needed, just verifying that no exception is thrown.
    }
}