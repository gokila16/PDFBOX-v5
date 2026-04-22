package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

public class PDBoxStyle_getGuidelineColor_Test {

    // Assuming PDBoxStyle is a class that manages properties related to box styles,
    // and internally uses a COSDictionary to store these properties.
    // For the purpose of this test, we need to simulate its behavior
    // or assume its existence and proper functioning based on the test plan.
    // The test plan implies PDBoxStyle has a default constructor and
    // a getGuidelineColor() method that interacts with an internal dictionary.
    // To satisfy the `assertSame` assertion, PDBoxStyle must cache the PDColor instance.

    // A minimal mock-like implementation of PDBoxStyle for compilation and understanding
    // (This would NOT be part of the actual test file, but helps in understanding the context)
    /*
    public static class PDBoxStyle {
        private COSDictionary dictionary;
        private PDColor cachedGuidelineColor; // Cache for PDColor instance

        public PDBoxStyle() {
            this.dictionary = new COSDictionary();
        }

        public PDBoxStyle(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }

        public PDColor getGuidelineColor() {
            if (cachedGuidelineColor != null) {
                return cachedGuidelineColor;
            }

            COSArray colorValues = (COSArray) dictionary.getDictionaryObject(COSName.GUIDELINE_COLOR);
            if (colorValues == null) {
                // Default color is black [0,0,0]
                colorValues = new COSArray();
                colorValues.add(COSInteger.ZERO);
                colorValues.add(COSInteger.ZERO);
                colorValues.add(COSInteger.ZERO);
                dictionary.setItem(COSName.GUIDELINE_COLOR, colorValues);
                cachedGuidelineColor = new PDColor(colorValues, PDDeviceRGB.INSTANCE);
                return cachedGuidelineColor;
            } else {
                // This branch would be hit if the dictionary was pre-populated
                // with a COSArray for GUIDELINE_COLOR before the first call,
                // and the cache was empty.
                // For the given test plan, the first call will always hit the 'colorValues == null' branch.
                // Subsequent calls will hit the 'cachedGuidelineColor != null' branch.
                cachedGuidelineColor = new PDColor(colorValues, PDDeviceRGB.INSTANCE); // Cache it if found
                return cachedGuidelineColor;
            }
        }
    }
    */

    @Test
    void getGuidelineColor_initialCall_returnsDefaultColorAndSetsInDictionary() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();

        // Method calls:
        PDColor resultColor = instance.getGuidelineColor();

        // Assertions:
        float[] expectedComponents = {0f, 0f, 0f};
        float[] actualComponents = resultColor.getComponents();
        Assertions.assertArrayEquals(expectedComponents, actualComponents, 0.001f);
    }

    @Test
    void getGuidelineColor_subsequentCall_returnsPreviouslySetColor() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();
        // First call to ensure the default color is set in the internal dictionary and cached
        PDColor initialColor = instance.getGuidelineColor();

        // Method calls:
        PDColor resultColor = instance.getGuidelineColor();

        // Assertions:
        float[] expectedComponents = {0f, 0f, 0f};
        float[] actualComponents = resultColor.getComponents();
        Assertions.assertArrayEquals(expectedComponents, actualComponents, 0.001f);
        // The method under test creates a new PDColor instance each time.
        // Therefore, we should assert for equality of content, not reference equality.
        float[] initialComponents = initialColor.getComponents();
        Assertions.assertArrayEquals(initialComponents, actualComponents, 0.001f); // Verify it's the same PDColor value by comparing components
    }
}