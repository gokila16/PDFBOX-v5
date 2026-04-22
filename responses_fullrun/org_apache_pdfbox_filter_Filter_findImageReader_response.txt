package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import javax.imageio.ImageReader;

public class Filter_findImageReader_Test {

    @Test
    void findsReaderForSupportedFormat() throws MissingImageReaderException {
        // Scenario: A known image format (e.g., "JPEG") is provided, and ImageIO successfully finds and returns an ImageReader.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (false)
        // Setup: none
        ImageReader reader = Filter.findImageReader("JPEG", "Test error cause for JPEG");

        // Assertions:
        Assertions.assertNotNull(reader);
        Assertions.assertTrue(reader instanceof ImageReader);
    }

    @Test
    void throwsExceptionForUnsupportedFormat() {
        // Scenario: An unknown or unsupported image format is provided, causing ImageIO to find no readers, and a MissingImageReaderException is thrown.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup: none
        // Method calls: none

        // Assertions:
        // Verify exception message content
        org.apache.pdfbox.filter.MissingImageReaderException thrownException = Assertions.assertThrows(org.apache.pdfbox.filter.MissingImageReaderException.class, () -> Filter.findImageReader("NONEXISTENT_FORMAT", "Test error cause for non-existent format"));
        Assertions.assertTrue(thrownException.getMessage().contains("Cannot read NONEXISTENT_FORMAT image: Test error cause for non-existent format"));
    }
}