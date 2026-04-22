package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDFieldFactory_createField_Test {

    @Test
    void testCreateTextField() throws Exception {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);
        PDAcroForm acroForm = new PDAcroForm(document);
        document.getDocumentCatalog().setAcroForm(acroForm);

        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.FT, COSName.TX); // Field Type: Text
        fieldDictionary.setString(COSName.T, "SampleTextField"); // Field Name

        PDAnnotationWidget widget = new PDAnnotationWidget();
        widget.setRectangle(new PDRectangle(50, 700, 100, 20));
        widget.setPage(page);
        page.getAnnotations().add(widget);

        // Reference PDFieldFactory via a static method call
        PDField field = PDFieldFactory.createField(acroForm, fieldDictionary, null);

        assertNotNull(field);
        assertTrue(field instanceof PDTextField);
        assertEquals("SampleTextField", field.getFullyQualifiedName());

        document.close();
    }

    @Test
    void testCreateButtonField() throws Exception {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);
        PDAcroForm acroForm = new PDAcroForm(document);
        document.getDocumentCatalog().setAcroForm(acroForm);

        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.FT, COSName.BTN); // Field Type: Button
        fieldDictionary.setString(COSName.T, "SampleButton"); // Field Name

        PDAnnotationWidget widget = new PDAnnotationWidget();
        widget.setRectangle(new PDRectangle(50, 650, 50, 20));
        widget.setPage(page);
        page.getAnnotations().add(widget);

        // Reference PDFieldFactory via a static method call
        PDField field = PDFieldFactory.createField(acroForm, fieldDictionary, null);

        assertNotNull(field);
        assertTrue(field instanceof PDButton);
        assertEquals("SampleButton", field.getFullyQualifiedName());

        document.close();
    }
}