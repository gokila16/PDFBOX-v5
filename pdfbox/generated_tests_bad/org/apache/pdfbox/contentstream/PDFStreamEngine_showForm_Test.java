package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.cos.COSDictionary;

class PDFStreamEngine_showForm_Test {

    /**
     * Verifies that calling `showForm` when the `currentPage` field is null throws an `IllegalStateException`.
     * This is the default state for a newly created PDFTextStripper instance before processing a page.
     * The test ensures that the method correctly handles the absence of a current page.
     * Covers branches: Branch 1 taken (currentPage == null)
     */
    @Test
    void showFormThrowsIllegalStateExceptionWhenCurrentPageIsNullByDefault() throws Exception {
        // Setup:
        PDFTextStripper instance = new PDFTextStripper();
        // The 'currentPage' field of 'instance' (inherited from PDFStreamEngine)
        // is expected to be null by default for a new PDFTextStripper instance
        // before any page processing has occurred.
        // Direct access to 'currentPage' (a protected field in a different package)
        // is not allowed under strict constraints, so we rely on its default null state.

        // Create a PDFormXObject. Its internal state is irrelevant for this test
        // as the IllegalStateException is thrown before its properties are accessed.
        // The previous attempt to use COSDictionary constructor was incorrect as PDFormXObject
        // does not have such a constructor. Assigning null, cast to PDFormXObject,
        // works because the IllegalStateException is thrown before 'form' is dereferenced.
        PDFormXObject form = (PDFormXObject) null;

        // Method calls & Assertions:
        // Expect an IllegalStateException because currentPage is null.
        Assertions.assertThrows(IllegalStateException.class, () -> instance.showForm(form));
    }
}