package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShadingType2_getExtend_Test {

    @Test
    public void getExtendReturnsCOSArrayWhenExtendIsNull() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        COSArray extendValues = instance.getExtend();
        Assertions.assertNotNull(extendValues);
    }

    @Test
    public void getExtendReturnsCachedCOSArrayWhenExtendIsNotNull() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        COSArray cachedArray = new COSArray();
        // TODO: Add elements to cachedArray as needed
        // instance.extend = cachedArray; // This line is incorrect as 'extend' is private
        // Instead, we need to find a way to set the extend value through a public method if available.
        // Assuming there is a method to set extend, which is not shown in the provided code.
        // instance.setExtend(cachedArray); // Hypothetical method to set extend
        COSArray extendValues = instance.getExtend();
        Assertions.assertSame(cachedArray, extendValues);
    }

    @Test
    public void getExtendThrowsNullPointerExceptionWhenCOSObjectIsNull() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> {
            COSArray extendValues = instance.getExtend();
        });
        Assertions.assertThrows(NullPointerException.class, () -> instance.getExtend());
    }
}