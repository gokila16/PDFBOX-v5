package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDDocument_getVersion_Test {

    @Test
    public void happyPathTest() throws Exception {
        // Setup
        PDDocument mockDocument = new PDDocument(1.3f, (String) null);
        float result = mockDocument.getVersion();
        
        // Assertions
        assertEquals(1.3f, result, 0.001f);
    }

    @Test
    public void catalogVersionTest() throws Exception {
        // Setup
        PDDocument mockDocument = new PDDocument(1.5f, "1.6");
        float result = mockDocument.getVersion();
        
        // Assertions
        assertEquals(1.6f, result, 0.001f);
    }

    @Test
    public void exceptionHandlingTest() throws Exception {
        // Setup
        PDDocument mockDocument = new PDDocument(1.5f, "invalid_version");
        float result = mockDocument.getVersion();
        
        // Assertions
        assertEquals(1.5f, result, 0.001f);
    }
}