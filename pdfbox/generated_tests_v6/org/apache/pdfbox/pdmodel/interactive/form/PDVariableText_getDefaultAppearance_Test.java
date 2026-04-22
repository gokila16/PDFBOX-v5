package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDVariableText_getDefaultAppearance_Test {

    @Test
    public void getDefaultAppearanceReturnsStringWhenCOSStringIsPresent() throws IOException, URISyntaxException {
        PDDocument _doc_instance = new PDDocument();
        PDTextField instance = new PDTextField(new PDAcroForm(_doc_instance));
        COSString defaultAppearance = COSString.parseHex("2F5465787420"); // Example hex for "/Text "
        instance.getInheritableAttribute(COSName.DA);
        Assertions.assertEquals("Text ", instance.getDefaultAppearance());
    }

    @Test
    public void getDefaultAppearanceReturnsNullWhenCOSBaseIsNotCOSString() throws IOException, URISyntaxException {
        PDDocument _doc_instance = new PDDocument();
        PDTextField instance = new PDTextField(new PDAcroForm(_doc_instance));
        COSBase nonStringBase = new COSNumber(123); // Example of a non-COSString
        instance.getInheritableAttribute(COSName.DA);
        Assertions.assertNull(instance.getDefaultAppearance());
    }

    @Test
    public void getDefaultAppearanceThrowsNullPointerExceptionWhenInheritableAttributeIsNull() throws IOException, URISyntaxException {
        PDDocument _doc_instance = new PDDocument();
        PDTextField instance = new PDTextField(new PDAcroForm(_doc_instance)); // No inheritable attribute set
        Assertions.assertThrows(NullPointerException.class, () -> instance.getDefaultAppearance());
    }
}