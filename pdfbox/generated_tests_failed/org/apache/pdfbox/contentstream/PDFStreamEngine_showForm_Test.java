package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_showForm_Test {

    @Test
    void throwsIllegalStateExceptionWhenCurrentPageIsNull() {
        // Fix: Add import for PDFTextStripper to resolve "cannot find symbol class PDFTextStripper"
        PDFStreamEngine instance = new PDFTextStripper();
        // Fix: Cast null to COSStream to resolve "reference to PDFormXObject is ambiguous"
        PDFormXObject form = new PDFormXObject((COSStream) null);

        // The error "cannot find symbol method assertThrows" indicates that the static import
        // for Assertions methods is not being recognized. Explicitly qualify the method call.
        Assertions.assertThrows(IllegalStateException.class, () -> instance.showForm(form));
    }

    @Test
    void doesNothingWhenCurrentPageIsNotNullAndFormLengthIsZero() throws IOException {
        // Fix: Add import for PDFTextStripper to resolve "cannot find symbol class PDFTextStripper"
        PDFStreamEngine instance = new PDFTextStripper();
        PDPage page = new PDPage();
        // Set currentPage using a public method, as direct field access is disallowed by rules.
        // PDFStreamEngine.processPage(PDPage) sets the currentPage field.
        instance.processPage(page); 
        // Fix: Cast null to COSStream to resolve "reference to PDFormXObject is ambiguous"
        PDFormXObject form = new PDFormXObject((COSStream) null);

        // The error "cannot find symbol method assertDoesNotThrow" indicates that the static import
        // for Assertions methods is not being recognized. Explicitly qualify the method call.
        Assertions.assertDoesNotThrow(() -> instance.showForm(form));
    }
}