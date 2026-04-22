package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.fixup.AcroFormDefaultFixup;
import org.apache.pdfbox.pdmodel.fixup.PDDocumentFixup;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;

public class PDDocumentCatalog_getAcroForm_Test
{
    @Test
    public void getAcroFormWithNullFixupAndNoAcroForm() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.removeItem(COSName.ACRO_FORM);
        PDDocumentFixup acroFormFixup = (PDDocumentFixup) null;

        // Method calls:
        PDAcroForm pdaAcroForm = catalog.getAcroForm(acroFormFixup);

        // Assertions:
        Assertions.assertEquals(null, pdaAcroForm);
    }

    @Test
    public void getAcroFormWithNullFixupAndExistingAcroForm() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDictionary acroFormDict = new COSDictionary();
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Corrected line
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.setItem(COSName.ACRO_FORM, acroFormDict);
        PDDocumentFixup acroFormFixup = (PDDocumentFixup) null;

        // Method calls:
        PDAcroForm pdaAcroForm = catalog.getAcroForm(acroFormFixup);

        // Assertions:
        Assertions.assertNotNull(pdaAcroForm);
    }

    @Test
    public void getAcroFormWithNewFixupFirstCallThenSameFixupSecondCall() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDictionary acroFormDict = new COSDictionary();
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Corrected line
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.setItem(COSName.ACRO_FORM, acroFormDict);
        PDDocumentFixup fixup = new AcroFormDefaultFixup(document);

        // Method calls:
        PDAcroForm firstAcroForm = catalog.getAcroForm(fixup);
        PDAcroForm secondAcroForm = catalog.getAcroForm(fixup);

        // Assertions:
        Assertions.assertNotNull(firstAcroForm);
        Assertions.assertSame(firstAcroForm, secondAcroForm);
    }

    @Test
    public void getAcroFormWithNewFixupFirstCallThenDifferentFixupSecondCall() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDictionary acroFormDict = new COSDictionary();
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Corrected line
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.setItem(COSName.ACRO_FORM, acroFormDict);
        PDDocumentFixup fixup1 = new AcroFormDefaultFixup(document);
        PDDocumentFixup fixup2 = new AcroFormDefaultFixup(document);

        // Method calls:
        PDAcroForm firstAcroForm = catalog.getAcroForm(fixup1);
        PDAcroForm secondAcroForm = catalog.getAcroForm(fixup2);

        // Assertions:
        Assertions.assertNotNull(firstAcroForm);
        Assertions.assertNotNull(secondAcroForm);
        Assertions.assertNotSame(firstAcroForm, secondAcroForm);
    }

    @Test
    public void getAcroFormWithFixupThenNullFixupCall() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDictionary acroFormDict = new COSDictionary();
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Corrected line
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.setItem(COSName.ACRO_FORM, acroFormDict);
        PDDocumentFixup fixup = new AcroFormDefaultFixup(document);
        PDDocumentFixup nullFixup = (PDDocumentFixup) null;

        // Method calls:
        PDAcroForm firstAcroForm = catalog.getAcroForm(fixup);
        PDAcroForm secondAcroForm = catalog.getAcroForm(nullFixup);

        // Assertions:
        Assertions.assertNotNull(firstAcroForm);
        Assertions.assertSame(firstAcroForm, secondAcroForm);
    }

    @Test
    public void getAcroFormWithFixupAndNoAcroFormInDocument() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        COSDictionary catalogDict = catalog.getCOSObject();
        catalogDict.removeItem(COSName.ACRO_FORM);
        PDDocumentFixup fixup = new AcroFormDefaultFixup(document);

        // Method calls:
        PDAcroForm pdaAcroForm = catalog.getAcroForm(fixup);

        // Assertions:
        Assertions.assertEquals(null, pdaAcroForm);
    }
}