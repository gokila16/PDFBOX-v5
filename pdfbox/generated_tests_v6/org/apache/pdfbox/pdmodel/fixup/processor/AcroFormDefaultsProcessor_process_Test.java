package org.apache.pdfbox.pdmodel.fixup.processor;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;

public class AcroFormDefaultsProcessor_process_Test {

    @Test
    public void processWithValidAcroForm() throws IOException, URISyntaxException {
        PDDocument document = PDDocument.load(getClass().getClassLoader().getResourceAsStream("valid-form.pdf"));
        AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(document);
        PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm(null);
        instance.process();
        Assertions.assertNotNull(acroForm, "Expected acroForm to be processed and not null.");
    }

    @Test
    public void processWithNullDocument() throws Exception {
        AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor((PDDocument) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(), "Expected NullPointerException when document is null.");
    }

    @Test
    public void processWithEmptyAcroForm() throws IOException, URISyntaxException {
        PDDocument document = PDDocument.load(getClass().getClassLoader().getResourceAsStream("empty-form.pdf"));
        AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(document);
        PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm(null);
        instance.process();
        Assertions.assertNotNull(acroForm, "Expected acroForm to be processed and not null.");
    }
}