package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFDocument_getCatalog_Test {

    private FDFDocument fdfDocument;

    @BeforeEach
    void setUp() {
        fdfDocument = new FDFDocument();
    }

    @Test
    void testGetCatalog_ShouldReturnNewCatalog() {
        // Act
        FDFCatalog catalog = fdfDocument.getCatalog();

        // Assert
        assertNotNull(catalog, "Expected a non-null FDFCatalog");
    }

    // Additional tests can be added here as needed
}