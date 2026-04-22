package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import java.lang.System;
import java.util.zip.Deflater;
import org.apache.commons.logging.Log;
import org.apache.pdfbox.filter.Filter;

// This test class assumes the existence of the 'Filter' class within the 'org.apache.pdfbox.filter' package,
// which contains the static method 'getCompressionLevel()' and the static field 'SYSPROP_DEFLATELEVEL',
// as well as a static 'LOG' field of type org.apache.commons.logging.Log.
// The definition of the 'Filter' class itself is not part of this output, as per instructions.

public class Filter_getCompressionLevel_Test {

    // Fields to store original system property state for cleanup in @AfterEach
    private String propertyKey;
    private String originalPropertyValue;

    @BeforeEach
    void setUp() {
        // Reset fields for each test. The specific propertyKey and originalPropertyValue
        // will be set within each test method's setup block.
        // This ensures that if a test doesn't modify a property, tearDown doesn't attempt to restore a non-existent one.
        propertyKey = null;
        originalPropertyValue = null;
    }

    @AfterEach
    void tearDown() {
        // Cleanup system property modified by the test
        if (propertyKey != null) {
            if (originalPropertyValue != null) {
                System.setProperty(propertyKey, originalPropertyValue);
            } else {
                System.clearProperty(propertyKey);
            }
        }
    }

    // Test 1: getCompressionLevel_noSystemPropertySet_returnsDefaultMinusOne
    @org.junit.jupiter.api.Test
    void getCompressionLevel_noSystemPropertySet_returnsDefaultMinusOne() {
        // Setup:
        propertyKey = org.apache.pdfbox.filter.Filter.SYSPROP_DEFLATELEVEL;
        originalPropertyValue = System.getProperty(propertyKey);
        System.clearProperty(propertyKey);
        // Cleanup in @AfterEach: if (originalProperty != null) System.setProperty(propertyKey, originalProperty); else System.clearProperty(propertyKey);

        // Method calls:
        int result = org.apache.pdfbox.filter.Filter.getCompressionLevel();

        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    // Test 2: getCompressionLevel_validSystemProperty_returnsCorrectValue
    @org.junit.jupiter.api.Test
    void getCompressionLevel_validSystemProperty_returnsCorrectValue() {
        // Setup:
        propertyKey = org.apache.pdfbox.filter.Filter.SYSPROP_DEFLATELEVEL;
        originalPropertyValue = System.getProperty(propertyKey);
        System.setProperty(propertyKey, "5");
        // Cleanup in @AfterEach: if (originalProperty != null) System.setProperty(propertyKey, originalProperty); else System.clearProperty(propertyKey);

        // Method calls:
        int result = org.apache.pdfbox.filter.Filter.getCompressionLevel();

        // Assertions:
        Assertions.assertEquals(5, result);
    }

    // Test 3: getCompressionLevel_systemPropertyBelowMin_returnsClampedMin
    @org.junit.jupiter.api.Test
    void getCompressionLevel_systemPropertyBelowMin_returnsClampedMin() {
        // Setup:
        propertyKey = org.apache.pdfbox.filter.Filter.SYSPROP_DEFLATELEVEL;
        originalPropertyValue = System.getProperty(propertyKey);
        System.setProperty(propertyKey, "-5");
        // Cleanup in @AfterEach: if (originalProperty != null) System.setProperty(propertyKey, originalProperty); else System.clearProperty(propertyKey);

        // Method calls:
        int result = org.apache.pdfbox.filter.Filter.getCompressionLevel();

        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    // Test 4: getCompressionLevel_systemPropertyAboveMax_returnsClampedMax
    @org.junit.jupiter.api.Test
    void getCompressionLevel_systemPropertyAboveMax_returnsClampedMax() {
        // Setup:
        propertyKey = org.apache.pdfbox.filter.Filter.SYSPROP_DEFLATELEVEL;
        originalPropertyValue = System.getProperty(propertyKey);
        System.setProperty(propertyKey, "10"); // 10 is greater than Deflater.BEST_COMPRESSION (which is 9)
        // Cleanup in @AfterEach: if (originalProperty != null) System.setProperty(propertyKey, originalProperty); else System.clearProperty(propertyKey);

        // Method calls:
        int result = org.apache.pdfbox.filter.Filter.getCompressionLevel();

        // Assertions:
        Assertions.assertEquals(Deflater.BEST_COMPRESSION, result);
    }

    // Test 5: getCompressionLevel_invalidSystemProperty_returnsDefaultCompressionAndLogsWarning
    @org.junit.jupiter.api.Test
    void getCompressionLevel_invalidSystemProperty_returnsDefaultCompressionAndLogsWarning() {
        // Setup:
        propertyKey = org.apache.pdfbox.filter.Filter.SYSPROP_DEFLATELEVEL;
        originalPropertyValue = System.getProperty(propertyKey);
        System.setProperty(propertyKey, "invalid");
        // Setup for capturing LOG.warn output would typically be here, but is not allowed by the rules.
        // Cleanup in @AfterEach: if (originalProperty != null) System.setProperty(propertyKey, originalProperty); else System.clearProperty(propertyKey);

        // Method calls:
        int result = org.apache.pdfbox.filter.Filter.getCompressionLevel();

        // Assertions:
        Assertions.assertEquals(Deflater.DEFAULT_COMPRESSION, result);
        // Assert that a warning was logged (direct assertion not possible under current rules without mocking).
    }
}