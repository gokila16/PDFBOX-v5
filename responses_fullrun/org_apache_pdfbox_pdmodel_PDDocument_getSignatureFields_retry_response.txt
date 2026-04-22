package org.apache.pdfbox.pdmodel;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_getSignatureFields_Test {

    @Test
    void getSignatureFields_noAcroForm() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("document_no_acroform.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        List<PDSignatureField> actualFields = document.getSignatureFields();
        Assertions.assertNotNull(actualFields);
        Assertions.assertTrue(actualFields.isEmpty());
        Assertions.assertEquals(0, actualFields.size());
    }

    @Test
    void getSignatureFields_acroFormWithNoFields() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("document_empty_acroform.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        List<PDSignatureField> actualFields = document.getSignatureFields();
        Assertions.assertNotNull(actualFields);
        Assertions.assertTrue(actualFields.isEmpty());
        Assertions.assertEquals(0, actualFields.size());
    }

    @Test
    void getSignatureFields_acroFormWithOnlyNonSignatureFields() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("document_only_text_fields.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        List<PDSignatureField> actualFields = document.getSignatureFields();
        Assertions.assertNotNull(actualFields);
        Assertions.assertTrue(actualFields.isEmpty());
        Assertions.assertEquals(0, actualFields.size());
    }

    @Test
    void getSignatureFields_acroFormWithOnlySignatureFields() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("document_only_signature_fields.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        List<PDSignatureField> actualFields = document.getSignatureFields();
        Assertions.assertNotNull(actualFields);
        Assertions.assertFalse(actualFields.isEmpty());
        Assertions.assertEquals(2, actualFields.size());
        Assertions.assertTrue(actualFields.stream().allMatch(field -> field instanceof PDSignatureField));
    }

    @Test
    void getSignatureFields_acroFormWithMixedFields() throws IOException, URISyntaxException {
        File pdfFile = new File(getClass().getClassLoader().getResource("document_mixed_fields.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        List<PDSignatureField> actualFields = document.getSignatureFields();
        Assertions.assertNotNull(actualFields);
        Assertions.assertFalse(actualFields.isEmpty());
        Assertions.assertEquals(1, actualFields.size());
        Assertions.assertTrue(actualFields.stream().allMatch(field -> field instanceof PDSignatureField));
    }
}