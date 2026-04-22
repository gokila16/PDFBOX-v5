package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDShading_getBackground_Test {

    private static class PDShadingImpl extends PDShading {
        // Concrete implementation of the abstract class for testing purposes
        public PDShadingImpl(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }
    }

    @Test
    void getBackgroundReturnsBackgroundWhenNotNull() throws Exception {
        COSArray backgroundArray = new COSArray();
        PDShading instance = new PDShadingImpl(new COSDictionary());
        instance.background = backgroundArray; // Assuming background is accessible for this test
        COSArray bg = instance.getBackground();
        Assertions.assertSame(backgroundArray, bg);
    }

    @Test
    void getBackgroundReturnsCOSArrayFromDictionaryWhenNull() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray backgroundArray = new COSArray();
        dictionary.set(COSName.BACKGROUND, backgroundArray); // Assuming a method to set in dictionary
        PDShading instance = new PDShadingImpl(dictionary);
        COSArray bg = instance.getBackground();
        Assertions.assertSame(backgroundArray, bg);
    }

    @Test
    void getBackgroundThrowsNullPointerExceptionWhenDictionaryIsNull() throws Exception {
        PDShading instance = new PDShadingImpl(null); // Assuming dictionary is accessible for this test
        Assertions.assertThrows(NullPointerException.class, () -> instance.getBackground());
    }
}