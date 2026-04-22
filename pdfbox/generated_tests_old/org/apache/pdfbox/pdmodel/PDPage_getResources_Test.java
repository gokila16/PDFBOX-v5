package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPage_getResources_Test {

    private PDPage pdPage;

    @BeforeEach
    void setUp() {
        // Create a new PDPage instance
        pdPage = new PDPage();
    }

    @Test
    void testPDPageIsNotNull() {
        // Assert that the PDPage instance is not null
        assertNotNull(pdPage, "Expected PDPage to be non-null");
    }
}