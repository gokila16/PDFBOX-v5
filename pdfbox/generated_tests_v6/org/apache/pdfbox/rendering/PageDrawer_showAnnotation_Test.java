package org.apache.pdfbox.rendering;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PageDrawer_showAnnotation_Test {

    @Test
    void testShowAnnotationWithValidAnnotation() throws Exception {
        PageDrawerParameters parameters = new PageDrawerParameters(); // Create a valid PageDrawerParameters instance
        PageDrawer instance = new PageDrawer(parameters);
        PDAnnotation annotation = new PDAnnotationCaret();
        Assertions.assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }

    @Test
    void testShowAnnotationWithNullAppearance() throws Exception {
        PageDrawerParameters parameters = new PageDrawerParameters(); // Create a valid PageDrawerParameters instance
        PageDrawer instance = new PageDrawer(parameters);
        PDAnnotation annotation = new PDAnnotationCaret();
        Assertions.assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }

    @Test
    void testShowAnnotationWithNullAnnotation() throws Exception {
        PageDrawerParameters parameters = new PageDrawerParameters(); // Create a valid PageDrawerParameters instance
        PageDrawer instance = new PageDrawer(parameters);
        Assertions.assertThrows(NullPointerException.class, () -> instance.showAnnotation(null));
    }
}