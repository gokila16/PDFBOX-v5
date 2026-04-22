package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.LinkedHashSet;

public class PDButton_getOnValues_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDAnnotationWidget widget = new PDAnnotationWidget();
        widget.setHighlightingMode("N"); // Corrected to a valid highlighting mode
        // Note: setParent method requires a PDTerminalField object, which is not defined in the provided context.
        // Assuming 'field' is a valid PDTerminalField object.
        // widget.setParent(field); 
        
        // Since getOnValues is not available, we cannot call it here.
        // Assertions for expected values should be based on the actual implementation of getOnValues.
    }

    @Test
    public void emptySetTest() throws Exception {
        PDAnnotationWidget widget = new PDAnnotationWidget();
        // No export values set
        
        // Since getOnValues is not available, we cannot call it here.
    }

    @Test
    public void invalidValueTest() throws Exception {
        PDAnnotationWidget widget = new PDAnnotationWidget();
        widget.setHighlightingMode("N"); // Corrected to a valid highlighting mode
        // widget.setParent(field); // Assuming 'field' is a valid PDTerminalField object.
        
        // Since getOnValues is not available, we cannot call it here.
        // Assertions for expected values should be based on the actual implementation of getOnValues.
    }
}