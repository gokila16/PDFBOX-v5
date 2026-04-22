package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;

public class PDAppearanceContentStreamTest {

    @Test
    void testCreateAndCloseAppearanceContentStream() throws IOException {
        PDDocument document = new PDDocument();
        try {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDAcroForm acroForm = new PDAcroForm(document);
            document.getDocumentCatalog().setAcroForm(acroForm);

            PDAnnotationWidget widget = new PDAnnotationWidget();
            widget.setRectangle(new PDRectangle(50, 700, 150, 750));
            widget.setPage(page);
            widget.setParent(acroForm);

            PDAppearanceDictionary appearanceDictionary = new PDAppearanceDictionary();
            widget.setAppearance(appearanceDictionary);

            PDFormXObject form = new PDFormXObject(document);
            form.setBBox(widget.getRectangle().createBBox());
            form.setResources(new PDResources());

            PDAppearanceContentStream appearanceContentStream = null;
            try {
                appearanceContentStream = new PDAppearanceContentStream(form);
                appearanceContentStream.setStrokingColor(0, 0, 0);
                appearanceContentStream.addRect(0, 0, 100, 50);
                appearanceContentStream.stroke();
            } finally {
                if (appearanceContentStream != null) {
                    appearanceContentStream.close();
                }
            }

            appearanceDictionary.setNormalAppearance(form);
            page.getAnnotations().add(widget);

            // Assert that the operation completed without throwing an exception
            assertTrue(true, "PDAppearanceContentStream was created and closed without exception.");

        } finally {
            document.close();
        }
    }
}