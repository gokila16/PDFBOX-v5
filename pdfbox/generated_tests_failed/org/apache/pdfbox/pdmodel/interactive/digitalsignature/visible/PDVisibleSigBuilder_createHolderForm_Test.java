package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDVisibleSigBuilder_createHolderForm_Test {

    @Test
    void createHolderForm_validInputs_executesSuccessfully() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDDocument document = new PDDocument(); // Initialize PDDocument
        PDStream holderFormStream = new PDStream(document); // Use initialized PDDocument
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createHolderForm(holderFormResources, holderFormStream, bbox));
        document.close(); // Clean up the document
    }

    @Test
    void createHolderForm_nullHolderFormStream_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, (PDStream) null, bbox));
    }

    @Test
    void createHolderForm_nullHolderFormResources_throwsNullPointerException() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument document = new PDDocument(); // Initialize PDDocument
        PDStream holderFormStream = new PDStream(document); // Use initialized PDDocument
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm((PDResources) null, holderFormStream, bbox));
        document.close(); // Clean up the document
    }

    @Test
    void createHolderForm_nullBBox_throwsNullPointerException() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDDocument document = new PDDocument(); // Initialize PDDocument
        PDStream holderFormStream = new PDStream(document); // Use initialized PDDocument

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, holderFormStream, (PDRectangle) null));
        document.close(); // Clean up the document
    }
}