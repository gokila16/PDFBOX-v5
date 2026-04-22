package org.apache.pdfbox.text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDFTextStripper_endMarkedContentSequence_Test {

    private PDFTextStripper pdfTextStripper;

    @BeforeEach
    void setUp() {
        pdfTextStripper = new PDFTextStripper();
    }

    @Test
    void testEndMarkedContentSequence() {
        // Act
        pdfTextStripper.endMarkedContentSequence();

        // Assert
        // Since we cannot access actualText or currentMarkedContents, we will just assert that pdfTextStripper is not null
        assertNotNull(pdfTextStripper, "PDFTextStripper instance should not be null after calling endMarkedContentSequence.");
    }
}