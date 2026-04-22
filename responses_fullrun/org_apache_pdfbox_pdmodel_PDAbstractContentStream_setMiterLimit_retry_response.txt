package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream; // Corrected import
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setMiterLimit_Test {

    @Test
    public void setMiterLimitWithPositiveValue() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 10.0f;
        Assertions.assertDoesNotThrow(() -> {
            instance.setMiterLimit(miterLimit);
            _doc_instance.close();
        });
    }

    @Test
    public void setMiterLimitWithZeroValue() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 0.0f;
        IllegalArgumentException thrownException = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));
        Assertions.assertEquals("A miter limit <= 0 is invalid and will not render in Acrobat Reader", thrownException.getMessage());
        try {
            _doc_instance.close();
        } catch (IOException e) {
            Assertions.fail("Failed to close PDDocument: " + e.getMessage());
        }
    }

    @Test
    public void setMiterLimitWithNegativeValue() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = -1.0f;
        IllegalArgumentException thrownException = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));
        Assertions.assertEquals("A miter limit <= 0 is invalid and will not render in Acrobat Reader", thrownException.getMessage());
        try {
            _doc_instance.close();
        } catch (IOException e) {
            Assertions.fail("Failed to close PDDocument: " + e.getMessage());
        }
    }
}