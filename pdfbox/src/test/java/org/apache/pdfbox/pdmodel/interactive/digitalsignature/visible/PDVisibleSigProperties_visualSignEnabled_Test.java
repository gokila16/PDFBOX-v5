package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class PDVisibleSigProperties_visualSignEnabled_Test {

    @Test
    void visualSignEnabledWithTrueReturnsThis() throws Exception {
        // Setup
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        boolean visualSignEnabled = true;

        // Method calls
        PDVisibleSigProperties result = instance.visualSignEnabled(visualSignEnabled);

        // Assertions
        Assertions.assertSame(instance, result);
    }

    @Test
    void visualSignEnabledWithFalseReturnsThis() throws Exception {
        // Setup
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        boolean visualSignEnabled = false;

        // Method calls
        PDVisibleSigProperties result = instance.visualSignEnabled(visualSignEnabled);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}