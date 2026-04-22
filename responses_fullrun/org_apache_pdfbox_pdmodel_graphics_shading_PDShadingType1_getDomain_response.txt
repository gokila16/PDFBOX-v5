package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDShadingType1_getDomain_Test
{
    @Test
    void getDomain_nullCOSDictionary_throwsNullPointerException()
    {
        PDShadingType1 instance = new PDShadingType1((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getDomain());
    }
}