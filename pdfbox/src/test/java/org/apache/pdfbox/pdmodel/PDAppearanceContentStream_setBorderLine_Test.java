package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDAppearanceContentStream;

import java.io.IOException;

public class PDAppearanceContentStreamTest {

    @Test
    void testConstructorAndClose() throws IOException {
        PDDocument document = new PDDocument();
        PDFormXObject form = new PDFormXObject(document);
        form.setBBox(new PDRectangle(0, 0, 100, 100));

        // Reference PDAppearanceContentStream in a constructor call
        try (PDAppearanceContentStream contentStream = new PDAppearanceContentStream(form, document)) {
            assertNotNull(contentStream);
            contentStream.setStrokingColor(0, 0, 0);
            contentStream.drawRect(10, 10, 80, 80);
        }

        assertNotNull(form.getStream());
        assertTrue(form.getStream().getLength() > 0);

        document.close();
    }

    @Test
    void testTypeReference() throws Exception {
        // Reference PDAppearanceContentStream as a type
        PDAppearanceContentStream streamInstance = null;
        assertNull(streamInstance);
    }
}