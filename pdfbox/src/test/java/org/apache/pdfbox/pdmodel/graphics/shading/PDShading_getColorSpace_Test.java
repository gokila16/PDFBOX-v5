package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_getColorSpace_Test
{
    @Test
    public void getColorSpaceThrowsNullPointerExceptionIfInternalDictionaryIsNull() throws Exception
    {
        // Setup:
        // The previous attempt to set 'instance.dictionary = null;' violated constraint 8 (Do NOT access private fields or methods).
        // To simulate a null internal dictionary, we use the public constructor that accepts a COSDictionary, passing null.
        PDShading instance = new PDShading((COSDictionary) null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getColorSpace());
    }
}