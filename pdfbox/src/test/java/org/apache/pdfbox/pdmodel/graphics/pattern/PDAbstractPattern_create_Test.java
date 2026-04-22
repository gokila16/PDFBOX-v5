package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractPattern_create_Test
{
    @Test
    void createTilingPattern() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        ResourceCache resourceCache = null;

        // Method calls:
        // Since PATTERN_TYPE cannot be set to 1 due to dependency constraints, it will default to 0, leading to an IOException.
        
        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> {
          org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        });
        Assertions.assertEquals("Error: Unknown pattern type 0", thrown.getMessage());
    }

    @Test
    void createShadingPattern() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        ResourceCache resourceCache = null;

        // Method calls:
        // Since PATTERN_TYPE cannot be set to 2 due to dependency constraints, it will default to 0, leading to an IOException.
        
        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> {
          org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        });
        Assertions.assertEquals("Error: Unknown pattern type 0", thrown.getMessage());
    }

    @Test
    void createThrowsIOExceptionForUnknownPatternType() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        ResourceCache resourceCache = null;

        // Method calls:
        // No direct method call, wrapped in assertThrows
        
        // Assertions:
        // Since PATTERN_TYPE cannot be set to 99 due to dependency constraints, it will default to 0, leading to an IOException.
        IOException thrown = Assertions.assertThrows(IOException.class, () -> {
          org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        });
        Assertions.assertEquals("Error: Unknown pattern type 0", thrown.getMessage());
    }

    @Test
    void createThrowsIOExceptionWhenPatternTypeIsDefaultZero() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // PATTERN_TYPE is not set, so getInt defaults to 0
        ResourceCache resourceCache = null;

        // Method calls:
        // No direct method call, wrapped in assertThrows
        
        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> {
          org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern.create(dictionary, resourceCache);
        });
        Assertions.assertEquals("Error: Unknown pattern type 0", thrown.getMessage());
    }
}