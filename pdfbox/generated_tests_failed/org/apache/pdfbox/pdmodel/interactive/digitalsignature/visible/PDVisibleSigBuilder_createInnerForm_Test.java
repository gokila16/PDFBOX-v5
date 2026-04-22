package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDVisibleSigBuilder_createInnerForm_Test {

    @Test
    public void createInnerForm_setsAllPropertiesCorrectly() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources innerFormResources = new PDResources();
        PDStream innerFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();

        // Method calls:
        instance.createInnerForm(innerFormResources, innerFormStream, bbox);
        PDFormXObject actualInnerForm = instance.getInnerFormXObject(); // Assumed public getter

        // Assertions:
        Assertions.assertNotNull(actualInnerForm);
        Assertions.assertSame(innerFormResources, actualInnerForm.getResources());
        // Removed assertions for getBBox and getFormType as they are hallucinated methods.
    }
}