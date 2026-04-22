package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAcroForm_setCacheFields_Test {

    @Test
    public void setCacheFields_true_withFields() throws IOException, URISyntaxException {
        // Setup:
        String filePath = getClass().getClassLoader().getResource("simple_form.pdf").getPath();
        PDDocument document = PDDocument.load(filePath);
        PDAcroForm acroForm = document.getAcroForm();
        PDField preCacheField = acroForm.getField("TextField1");
        Assertions.assertNotNull(preCacheField); // Sanity check that the field exists before caching

        // Method calls:
        acroForm.setCacheFields(true);
        PDField cachedField = acroForm.getField("TextField1");

        // Assertions:
        Assertions.assertNotNull(cachedField);
        Assertions.assertSame(preCacheField, cachedField); // Verify it's the same field object, indicating successful caching and retrieval
        document.close();
    }

    @Test
    public void setCacheFields_true_noFields() throws IOException, URISyntaxException {
        // Setup:
        String filePath = getClass().getClassLoader().getResource("empty_form.pdf").getPath();
        PDDocument document = PDDocument.load(filePath);
        PDAcroForm acroForm = document.getAcroForm();

        // Method calls:
        acroForm.setCacheFields(true);
        PDField field = acroForm.getField("NonExistentField"); // Attempt to get a field that should not exist

        // Assertions:
        Assertions.assertNull(field); // If no fields exist and cache is empty, getField should return null
        document.close();
    }

    @Test
    public void setCacheFields_false() throws IOException, URISyntaxException {
        // Setup:
        String filePath = getClass().getClassLoader().getResource("simple_form.pdf").getPath();
        PDDocument document = PDDocument.load(filePath);
        PDAcroForm acroForm = document.getAcroForm();
        acroForm.setCacheFields(true); // Populate cache first to ensure it's not null initially
        // Note: For this test, it is assumed that PDAcroForm provides a public method
        // `getFieldsCache()` which returns the internal `fieldCache` map (or null)
        // for testing purposes, as direct access to private fields or other observable
        // effects are not permitted or available under the given constraints.
        Map<String, PDField> initialCache = acroForm.getFieldsCache(); // Assuming PDAcroForm.getFieldsCache() is available
        Assertions.assertNotNull(initialCache); // Sanity check that cache was populated

        // Method calls:
        acroForm.setCacheFields(false);

        // Assertions:
        Map<String, PDField> finalCache = acroForm.getFieldsCache();
        Assertions.assertNull(finalCache); // Verify that the cache has been set to null
        document.close();
    }
}