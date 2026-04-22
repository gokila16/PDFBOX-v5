package org.apache.pdfbox.cos;

import org.junit.jupiter.api.*;

class COSArray_growToSize_Test
{
    @Test
    void growToSize_arrayGrowsWhenInitialSizeIsSmaller() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary object = new org.apache.pdfbox.cos.COSDictionary();
        
        array.growToSize(3, object);
        
        org.junit.jupiter.api.Assertions.assertEquals(3, array.size());
        org.junit.jupiter.api.Assertions.assertSame(object, array.get(0));
        org.junit.jupiter.api.Assertions.assertSame(object, array.get(1));
        org.junit.jupiter.api.Assertions.assertSame(object, array.get(2));
    }

    @Test
    void growToSize_arrayDoesNotGrowWhenInitialSizeIsLarger() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary object = new org.apache.pdfbox.cos.COSDictionary();
        array.add(object);
        array.add(object);
        array.add(object);
        array.add(object);
        array.add(object);
        
        array.growToSize(3, object);
        
        org.junit.jupiter.api.Assertions.assertEquals(5, array.size());
        org.junit.jupiter.api.Assertions.assertSame(object, array.get(0));
    }

    @Test
    void growToSize_arrayDoesNotGrowWhenInitialSizeIsEqual() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary object = new org.apache.pdfbox.cos.COSDictionary();
        array.add(object);
        array.add(object);
        array.add(object);
        
        array.growToSize(3, object);
        
        org.junit.jupiter.api.Assertions.assertEquals(3, array.size());
        org.junit.jupiter.api.Assertions.assertSame(object, array.get(0));
    }

    @Test
    void growToSize_withNullObject() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSBase nullObject = (org.apache.pdfbox.cos.COSBase) null;
        
        array.growToSize(2, nullObject);
        
        org.junit.jupiter.api.Assertions.assertEquals(2, array.size());
        org.junit.jupiter.api.Assertions.assertNull(array.get(0));
        org.junit.jupiter.api.Assertions.assertNull(array.get(1));
    }

    @Test
    void growToSize_targetSizeZero() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary object = new org.apache.pdfbox.cos.COSDictionary();
        
        array.growToSize(0, object);
        
        org.junit.jupiter.api.Assertions.assertEquals(0, array.size());
    }

    @Test
    void growToSize_targetSizeNegative() throws Exception
    {
        org.apache.pdfbox.cos.COSArray array = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary object = new org.apache.pdfbox.cos.COSDictionary();
        
        array.growToSize(-1, object);
        
        org.junit.jupiter.api.Assertions.assertEquals(0, array.size());
    }
}