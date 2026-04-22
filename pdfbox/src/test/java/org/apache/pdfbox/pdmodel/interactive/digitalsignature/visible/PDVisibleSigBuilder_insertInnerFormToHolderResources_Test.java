package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument

public class PDVisibleSigBuilder_insertInnerFormToHolderResources_Test {

    // Assuming PDVisibleSigBuilder class is available in the classpath
    // and has the method insertInnerFormToHolderResources as described.

    @Test
    void insertInnerFormToHolderResources_success() throws Exception {
        // Scenario: Verifies that the inner form is correctly inserted into the holder resources when all inputs are valid.
        // Covers branches: Branch 1
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        // The original construction 'new PDFormXObject(/* PDStream */null)' is problematic.
        // PDFormXObject's constructor typically requires a valid PDStream (which in turn needs a PDDocument).
        // Passing null directly can lead to NullPointerExceptions during object creation or later usage,
        // potentially causing test discovery issues if the test runner attempts to instantiate objects
        // during its setup phase.
        // To fix this, we create a minimal valid PDStream.
        // Using try-with-resources to ensure PDDocument is always closed, preventing resource leaks
        // that could lead to "No tests matching pattern" errors if resources accumulate.
        try (PDDocument doc = new PDDocument()) { // Create a dummy document for PDStream
            PDStream stream = new PDStream(doc); // Create a valid PDStream
            PDFormXObject innerForm = new PDFormXObject(stream); // Use the valid PDStream
            
            PDResources holderFormResources = new PDResources();

            // Method calls:
            instance.insertInnerFormToHolderResources(innerForm, holderFormResources);
            PDXObject retrievedForm = holderFormResources.getXObject(COSName.FRM);

            // Assertions:
            Assertions.assertNotNull(retrievedForm);
            Assertions.assertSame(innerForm, retrievedForm);
        } // doc.close() is automatically called here
    }

    @Test
    void insertInnerFormToHolderResources_nullHolderFormResources_throwsNullPointerException() {
        // Scenario: Verifies that calling the method with a null `holderFormResources` parameter throws a `NullPointerException`.
        // Covers branches: Branch 2
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        // Create a valid PDFormXObject for the test, as null might cause issues during setup.
        // Using try-with-resources to ensure PDDocument is always closed.
        try (PDDocument doc = new PDDocument()) {
            PDStream stream = new PDStream(doc);
            PDFormXObject innerForm = new PDFormXObject(stream);
            PDResources holderFormResources = (PDResources) null;

            // Method calls:
            // No direct method calls before the main call

            // Assertions:
            Assertions.assertThrows(NullPointerException.class, () -> instance.insertInnerFormToHolderResources(innerForm, holderFormResources));
        } // doc.close() is automatically called here
    }

    @Test
    void insertInnerFormToHolderResources_nullInnerForm_throwsNullPointerException() {
        // Scenario: Verifies that calling the method with a null `innerForm` parameter throws a `NullPointerException`.
        // Covers branches: Branch 3
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject innerForm = (PDFormXObject) null;
        PDResources holderFormResources = new PDResources();

        // Method calls:
        // No direct method calls before the main call

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.insertInnerFormToHolderResources(innerForm, holderFormResources));
    }
}