package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Properties;
import java.util.logging.Logger;
import java.util.zip.Deflater; // Importing Deflater

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Filter_getCompressionLevel_Test {

    private static final Logger LOG = Logger.getLogger(Filter_getCompressionLevel_Test.class.getName());

    @BeforeEach
    public void setUp() {
        // Reset the system property before each test
        System.clearProperty(Filter.SYSPROP_DEFLATELEVEL);
    }

    @Test
    public void testGetCompressionLevel_DefaultValue() {
        // Test the default compression level when no property is set
        int expectedCompressionLevel = Deflater.DEFAULT_COMPRESSION;
        int actualCompressionLevel = Filter.getCompressionLevel();
        assertEquals(expectedCompressionLevel, actualCompressionLevel, "Expected default compression level to be used.");
    }

    @Test
    public void testGetCompressionLevel_ValidCompressionLevel() {
        // Test with a valid compression level
        System.setProperty(Filter.SYSPROP_DEFLATELEVEL, "5");
        int expectedCompressionLevel = 5;
        int actualCompressionLevel = Filter.getCompressionLevel();
        assertEquals(expectedCompressionLevel, actualCompressionLevel, "Expected compression level to be 5.");
    }

    @Test
    public void testGetCompressionLevel_ExceedsMaxCompression() {
        // Test with a compression level greater than the maximum
        System.setProperty(Filter.SYSPROP_DEFLATELEVEL, "10");
        int expectedCompressionLevel = Deflater.BEST_COMPRESSION;
        int actualCompressionLevel = Filter.getCompressionLevel();
        assertEquals(expectedCompressionLevel, actualCompressionLevel, "Expected compression level to be capped at BEST_COMPRESSION.");
    }

    @Test
    public void testGetCompressionLevel_BelowMinCompression() {
        // Test with a compression level less than the minimum
        System.setProperty(Filter.SYSPROP_DEFLATELEVEL, "-5");
        int expectedCompressionLevel = -1;
        int actualCompressionLevel = Filter.getCompressionLevel();
        assertEquals(expectedCompressionLevel, actualCompressionLevel, "Expected compression level to be capped at -1.");
    }

    @Test
    public void testGetCompressionLevel_InvalidNumberFormat() {
        // Test with an invalid compression level
        System.setProperty(Filter.SYSPROP_DEFLATELEVEL, "invalid");
        int expectedCompressionLevel = -1;
        int actualCompressionLevel = Filter.getCompressionLevel();
        assertEquals(expectedCompressionLevel, actualCompressionLevel, "Expected compression level to be -1 for invalid input.");
    }
}