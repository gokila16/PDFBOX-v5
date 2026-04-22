package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument

public class PDVisibleSigBuilder_injectProcSetArray_Test {

    @Test
    void happyPathAllParametersValid() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = new PDPage();
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = new PDResources();
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenInnerFormIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject innerForm = null;
        PDPage page = new PDPage();
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = new PDResources();
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenPageIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = null;
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = new PDResources();
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenInnerFormResourcesIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = new PDPage();
        PDResources innerFormResources = null;
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = new PDResources();
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenImageFormResourcesIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = new PDPage();
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = null;
        PDResources holderFormResources = new PDResources();
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenHolderFormResourcesIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = new PDPage();
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = null;
        COSArray procSet = new COSArray();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }

    @Test
    void throwsNullPointerExceptionWhenProcSetIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Corrected line: Provide a valid PDStream by creating a PDDocument, as PDFormXObject constructor requires a non-null PDStream
        PDFormXObject innerForm = new PDFormXObject(new PDStream(new PDDocument()));
        PDPage page = new PDPage();
        PDResources innerFormResources = new PDResources();
        PDResources imageFormResources = new PDResources();
        PDResources holderFormResources = new PDResources();
        COSArray procSet = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet));
    }
}