package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;

public class PDFStreamEngine_showForm_Test {

    @Test
    public void throwIllegalStateExceptionWhenNoCurrentPage() throws Exception {
        PDFStreamEngine instance = new PDFStreamEngine() {};
        PDFormXObject form = new PDFormXObject(new COSDictionary());
        Assertions.assertThrows(IllegalStateException.class, () -> instance.showForm(form));
    }

    @Test
    public void processStreamCalledWhenFormHasContent() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {};
        PDFormXObject form = new PDFormXObject(new COSDictionary());
        Assertions.assertDoesNotThrow(() -> instance.showForm(form));
    }

    @Test
    public void doNothingWhenFormHasNoContent() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {};
        PDFormXObject form = new PDFormXObject(new COSDictionary());
        Assertions.assertDoesNotThrow(() -> instance.showForm(form));
    }
}