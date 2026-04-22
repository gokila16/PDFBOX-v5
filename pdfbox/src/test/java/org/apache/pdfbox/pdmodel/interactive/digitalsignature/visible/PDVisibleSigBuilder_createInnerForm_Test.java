package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDVisibleSigBuilder_createInnerForm_Test {

    @Test
    void createInnerForm_successfulExecution() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources innerFormResources = new PDResources();
        // The original line caused a NullPointerException because PDStream's constructor
        // requires a non-null PDDocument object to function correctly.
        // We instantiate a new PDDocument to satisfy this requirement.
        PDStream innerFormStream = new PDStream(new PDDocument());
        PDRectangle bbox = new PDRectangle();

        // Method calls:
        // The method call is wrapped in assertDoesNotThrow to verify successful execution.
        
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createInnerForm(innerFormResources, innerFormStream, bbox));
    }
}