package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fixup.AcroFormDefaultFixup;
import org.apache.pdfbox.pdmodel.fixup.PDDocumentFixup;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_getAcroForm_Test {

    @Test
    public void getAcroFormReturnsNonNullWhenAcroFormExists() throws IOException {
        COSDictionary dict = new COSDictionary();
        // Setup a valid AcroForm structure in dict
        dict.setItem(COSName.ACRO_FORM, new COSDictionary());
        
        PDDocumentFixup fixup = new AcroFormDefaultFixup(new PDDocument());
        PDDocument document = new PDDocument();
        document.setDocumentCatalog(new PDDocumentCatalog(document, dict));
        
        PDAcroForm acroForm = new PDAcroForm(document, dict);
        PDAcroForm result = document.getDocumentCatalog().getAcroForm(fixup);
        Assertions.assertNotNull(result);
    }

    @Test
    public void getAcroFormReturnsNullWhenNoAcroFormExists() throws IOException {
        COSDictionary dict = new COSDictionary();
        // Setup without an AcroForm structure
        PDDocument document = new PDDocument();
        document.setDocumentCatalog(new PDDocumentCatalog(document, dict));
        
        PDAcroForm result = document.getDocumentCatalog().getAcroForm(null);
        Assertions.assertNull(result);
    }

    @Test
    public void getAcroFormThrowsNullPointerExceptionWhenFixupIsNull() throws IOException {
        PDDocument document = new PDDocument();
        Assertions.assertThrows(NullPointerException.class, () -> document.getDocumentCatalog().getAcroForm(null));
    }
}