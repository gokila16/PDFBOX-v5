package com.example.document;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FDFDocumentTest {

    @Test
    void testFDFDocumentInstantiation() throws Exception {
        FDFDocument document = new FDFDocument();
        assertNotNull(document, "FDFDocument instance should not be null after creation.");
    }
}