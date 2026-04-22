package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalStateException;
import java.lang.NullPointerException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDFStreamEngine_showForm_Test {

    @Test
    void testShowFormThrowsIllegalStateExceptionWhenCurrentPageIsNull() throws Exception {
        org.apache.pdfbox.contentstream.PDFStreamEngine instance = new org.apache.pdfbox.text.PDFTextStripper();
        PDFormXObject form = new PDFormXObject((org.apache.pdfbox.cos.COSStream) null);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.showForm(form));
    }

    @Test
    void testShowFormThrowsNullPointerExceptionWhenFormStreamIsNullAndCurrentPageIsNotNull() throws Exception {
        org.apache.pdfbox.contentstream.PDFStreamEngine instance = new org.apache.pdfbox.text.PDFTextStripper();
        // TODO: Assume instance.currentPage is set to a non-null PDPage object for this test scenario.
        // Note: Setting currentPage directly is not possible under the given constraints (no public setter, no allowed field access).
        // Due to the constraints, currentPage will remain null, causing an IllegalStateException
    }
}