package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.text.PDFTextStripper;

class PDFStreamEngine_decreaseLevel_Test {

    @Test
    void decreaseLevelWhenLevelIsPositive() throws Exception {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        // Method calls
        instance.decreaseLevel(); // level becomes 0
        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.decreaseLevel()); // Ensures no exception is thrown
    }

    @Test
    void decreaseLevelWhenLevelBecomesNegative() throws Exception {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        // Method calls
        instance.decreaseLevel(); // level becomes 0
        instance.decreaseLevel(); // level becomes -1, triggering the LOG.error branch
        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.decreaseLevel()); // Ensures no exception is thrown
    }
}