package org.apache.pdfbox.pdmodel.fixup;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;

public class AcroFormDefaultFixup_apply_Test {

    @Test
    public void applyMethodHappyPath() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument(); // TODO: Load a valid PDF document with fields
        AcroFormDefaultFixup instance = new AcroFormDefaultFixup(document);
        instance.apply();
        PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm(null); // Assign to a variable
        Assertions.assertNotNull(acroForm); // Check that AcroForm is not null
    }

    @Test
    public void applyMethodWithNoFields() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument(); // TODO: Load a valid PDF document with no fields
        AcroFormDefaultFixup instance = new AcroFormDefaultFixup(document);
        instance.apply();
        PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm(null); // Assign to a variable
        Assertions.assertNotNull(acroForm); // Check that AcroForm is not null
    }

    @Test
    public void applyMethodWithNullDocument() throws Exception {
        AcroFormDefaultFixup instance = new AcroFormDefaultFixup((PDDocument) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.apply());
    }
}