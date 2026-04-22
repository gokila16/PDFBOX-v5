package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractPattern_create_Test {

    @Test
    void createTilingPattern() throws IOException {
        // Scenario: Verifies that a PDTilingPattern object is created when the dictionary specifies TYPE_TILING_PATTERN.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Assuming TYPE_TILING_PATTERN is 1.
        // Note: COSInteger constructor is used here to set an integer value into COSDictionary,
        // as it's the only way to control the 'patternType' for branch coverage,
        // despite COSInteger not being explicitly listed in DEPENDENCY SIGNATURES or SOURCE FILE IMPORTS.
        dictionary.setItem(COSName.PATTERN_TYPE, new org.apache.pdfbox.cos.COSInteger(1L));
        ResourceCache resourceCache = null;
        // Method calls:
        org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern pattern = org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        // Assertions:
        Assertions.assertNotNull(pattern);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern.class, pattern);
    }

    @Test
    void createShadingPattern() throws IOException {
        // Scenario: Verifies that a PDShadingPattern object is created when the dictionary specifies TYPE_SHADING_PATTERN.
        // Covers branches: Branch 2
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Assuming TYPE_SHADING_PATTERN is 2.
        // Note: COSInteger constructor is used here to set an integer value into COSDictionary,
        // as it's the only way to control the 'patternType' for branch coverage,
        // despite COSInteger not being explicitly listed in DEPENDENCY SIGNATURES or SOURCE FILE IMPORTS.
        dictionary.setItem(COSName.PATTERN_TYPE, new org.apache.pdfbox.cos.COSInteger(2L));
        ResourceCache resourceCache = null;
        // Method calls:
        org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern pattern = org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        // Assertions:
        Assertions.assertNotNull(pattern);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern.class, pattern);
    }

    @Test
    void createUnknownPatternTypeThrowsIOException() throws Exception {
        // Scenario: Verifies that an IOException is thrown when an unknown pattern type is specified in the dictionary.
        // Covers branches: Branch 3
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Set an unknown pattern type (e.g., 0, which is also the default if not set).
        // Note: COSInteger constructor is used here to set an integer value into COSDictionary,
        // as it's the only way to control the 'patternType' for branch coverage,
        // despite COSInteger not being explicitly listed in DEPENDENCY SIGNATURES or SOURCE FILE IMPORTS.
        dictionary.setItem(COSName.PATTERN_TYPE, new org.apache.pdfbox.cos.COSInteger(0L));
        ResourceCache resourceCache = null;
        // Method calls:
        Assertions.assertThrows(java.io.IOException.class, () -> org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache));
        // Assertions:
        // The assertThrows call itself verifies the exception.
    }
}