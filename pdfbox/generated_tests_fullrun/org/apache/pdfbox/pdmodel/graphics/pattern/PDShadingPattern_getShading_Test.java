package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger; // Added this import to allow creation of COSInteger
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDShadingPattern_getShading_Test {

    @Test
    public void getShading_firstCall_shadingExists() throws IOException {
        // Setup:
        COSDictionary shadingDictionary = new COSDictionary();
        // The original error "Unknown shading type 0" occurs because the shadingDictionary
        // is empty and thus lacks a /ShadingType entry, which is required by PDShading.create().
        // A valid shading dictionary also requires a /ColorSpace entry.
        shadingDictionary.setItem(COSName.SHADING_TYPE, COSInteger.get(1)); // Set a valid shading type (e.g., 1 for function-based shading)
        shadingDictionary.setItem(COSName.COLORSPACE, COSName.DEVICERGB); // Set a required color space
        
        COSDictionary patternDictionary = new COSDictionary();
        patternDictionary.setItem(COSName.SHADING, shadingDictionary);
        PDShadingPattern instance = new PDShadingPattern(patternDictionary);
        // Method calls:
        PDShading resultShading = instance.getShading();
        // Assertions:
        assertNotNull(resultShading);
    }

    @Test
    public void getShading_firstCall_shadingDoesNotExist() throws IOException {
        // Setup:
        COSDictionary patternDictionary = new COSDictionary(); // No COSName.SHADING entry
        PDShadingPattern instance = new PDShadingPattern(patternDictionary);
        // Method calls:
        PDShading resultShading = instance.getShading();
        // Assertions:
        assertNull(resultShading);
    }

    @Test
    public void getShading_secondCall_returnsCachedShading() throws IOException {
        // Setup:
        COSDictionary shadingDictionary = new COSDictionary();
        // The original error "Unknown shading type 0" occurs because the shadingDictionary
        // is empty and thus lacks a /ShadingType entry, which is required by PDShading.create().
        // A valid shading dictionary also requires a /ColorSpace entry.
        shadingDictionary.setItem(COSName.SHADING_TYPE, COSInteger.get(1)); // Set a valid shading type (e.g., 1 for function-based shading)
        shadingDictionary.setItem(COSName.COLORSPACE, COSName.DEVICERGB); // Set a required color space
        
        COSDictionary patternDictionary = new COSDictionary();
        patternDictionary.setItem(COSName.SHADING, shadingDictionary);
        PDShadingPattern instance = new PDShadingPattern(patternDictionary);
        // Method calls:
        PDShading firstShading = instance.getShading();
        PDShading secondShading = instance.getShading();
        // Assertions:
        assertNotNull(firstShading);
        assertNotNull(secondShading);
        assertSame(firstShading, secondShading);
    }
}