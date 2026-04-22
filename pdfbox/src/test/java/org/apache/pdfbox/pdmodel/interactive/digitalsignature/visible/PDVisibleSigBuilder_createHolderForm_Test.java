package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.lang.NullPointerException;

public class PDVisibleSigBuilder_createHolderForm_Test {

    @Test
    public void createHolderForm_validInputs_executesSuccessfully() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDStream holderFormStream = new PDStream(/* PDDocument */null);
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createHolderForm(holderFormResources, holderFormStream, bbox));
    }

    @Test
    public void createHolderForm_nullHolderFormStream_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDStream holderFormStream = (PDStream) null;
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, holderFormStream, bbox));
    }

    @Test
    public void createHolderForm_nullHolderFormResources_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = (PDResources) null;
        PDStream holderFormStream = new PDStream(/* PDDocument */null);
        PDRectangle bbox = new PDRectangle();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, holderFormStream, bbox));
    }

    @Test
    public void createHolderForm_nullBBox_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        PDStream holderFormStream = new PDStream(/* PDDocument */null);
        PDRectangle bbox = (PDRectangle) null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, holderFormStream, bbox));
    }
}