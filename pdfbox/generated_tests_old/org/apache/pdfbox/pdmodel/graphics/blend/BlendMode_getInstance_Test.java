package org.apache.pdfbox.pdmodel.graphics.blend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

class BlendMode_getInstance_Test {

    // Mocking the BLEND_MODES map for testing purposes
    private static final Map<COSBase, BlendMode> BLEND_MODES = new HashMap<>();

    static {
        // Assuming BlendMode has a static field for different blend modes
        BLEND_MODES.put(COSName.getPDFName("Multiply"), BlendMode.MULTIPLY);
        BLEND_MODES.put(COSName.getPDFName("Screen"), BlendMode.SCREEN);
        // Add other blend modes as needed
    }

    @Test
    void testGetInstanceWithSingleCOSName() {
        // Given a COSName representing a blend mode
        COSBase cosBlendMode = COSName.getPDFName("Multiply");

        // When calling getInstance
        BlendMode result = BlendMode.getInstance(cosBlendMode);

        // Then the result should be the corresponding BlendMode
        assertEquals(BlendMode.MULTIPLY, result, "Expected blend mode to be MULTIPLY");
    }

    @Test
    void testGetInstanceWithCOSArrayContainingCOSNames() {
        // Given a COSArray containing multiple COSNames
        COSArray cosBlendModeArray = new COSArray();
        cosBlendModeArray.add(COSName.getPDFName("Screen"));
        cosBlendModeArray.add(COSName.getPDFName("Multiply")); // This should be ignored since "Screen" is first

        // When calling getInstance
        BlendMode result = BlendMode.getInstance(cosBlendModeArray);

        // Then the result should be the corresponding BlendMode for "Screen"
        assertEquals(BlendMode.SCREEN, result, "Expected blend mode to be SCREEN");
    }

    @Test
    void testGetInstanceWithUnknownBlendMode() {
        // Given a COSName that does not correspond to any known blend mode
        COSBase cosBlendMode = COSName.getPDFName("UnknownBlendMode");

        // When calling getInstance
        BlendMode result = BlendMode.getInstance(cosBlendMode);

        // Then the result should be the default BlendMode.NORMAL
        assertEquals(BlendMode.NORMAL, result, "Expected blend mode to be NORMAL for unknown blend mode");
    }

    @Test
    void testGetInstanceWithEmptyCOSArray() {
        // Given an empty COSArray
        COSArray emptyCosBlendModeArray = new COSArray();

        // When calling getInstance
        BlendMode result = BlendMode.getInstance(emptyCosBlendModeArray);

        // Then the result should be the default BlendMode.NORMAL
        assertEquals(BlendMode.NORMAL, result, "Expected blend mode to be NORMAL for empty COSArray");
    }
}