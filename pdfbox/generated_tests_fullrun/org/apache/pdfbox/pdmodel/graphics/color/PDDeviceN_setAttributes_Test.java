package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNull;

public class PDDeviceN_setAttributes_Test
{
    @Test
    void setAttributesWithNullRemovesAttributes() throws Exception
    {
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN instance = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN();
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes initialAttributes = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes();
        instance.setAttributes(initialAttributes); // Ensure array is populated before removing
        COSArray cosArrayBeforeNull = (COSArray) instance.getCOSObject();
        int sizeBeforeNull = cosArrayBeforeNull.size();

        instance.setAttributes(null);

        Assertions.assertNull(instance.getAttributes());
        COSArray cosArrayAfterNull = (COSArray) instance.getCOSObject();
        Assertions.assertEquals(sizeBeforeNull - 1, cosArrayAfterNull.size());
    }

    @Test
    void setAttributesWithNonNullAndSmallArray() throws Exception
    {
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN instance = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN();
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes attributes = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes();
        COSArray initialArray = (COSArray) instance.getCOSObject();
        int initialSize = initialArray.size();

        instance.setAttributes(attributes);

        Assertions.assertSame(attributes, instance.getAttributes());
        COSArray cosArray = (COSArray) instance.getCOSObject();
        Assertions.assertTrue(cosArray.size() > initialSize);
    }

    @Test
    void setAttributesWithNonNullAndLargeArray() throws Exception
    {
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN instance = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN();
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes dummyAttributes = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes();
        instance.setAttributes(dummyAttributes); // Populate the array to be large enough
        COSArray cosArrayBefore = (COSArray) instance.getCOSObject();
        int sizeBefore = cosArrayBefore.size();
        org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes newAttributes = new org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes();

        instance.setAttributes(newAttributes);

        Assertions.assertSame(newAttributes, instance.getAttributes());
        COSArray cosArrayAfter = (COSArray) instance.getCOSObject();
        Assertions.assertEquals(sizeBefore, cosArrayAfter.size());
    }
}