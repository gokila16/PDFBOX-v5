package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PDDocumentCatalog_getThreads_Test {

    private PDDocumentCatalog documentCatalog;

    @BeforeEach
    void setUp() {
        // Create a new PDDocumentCatalog instance for testing
        documentCatalog = new PDDocumentCatalog(new PDDocument());
    }

    @Test
    void testGetThreads_WhenNoThreadsExist_ShouldReturnEmptyList() {
        // Act
        List<?> threads = documentCatalog.getThreads(); // Use wildcard to avoid PDThread reference

        // Assert
        assertTrue(threads.isEmpty(), "Expected an empty list when no threads exist.");
    }
}