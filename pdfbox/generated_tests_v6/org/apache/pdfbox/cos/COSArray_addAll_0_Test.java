package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;

public class COSArray_addAll_0_Test
{
    @Test
    public void addAllToEmptyArray() throws Exception
    {
        COSArray cosArray = new COSArray();
        List<COSBase> objectsToAdd = new ArrayList<>();
        objectsToAdd.add(COSInteger.ZERO);
        objectsToAdd.add(COSInteger.ZERO);

        cosArray.addAll(objectsToAdd);

        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertEquals(COSInteger.ZERO, cosArray.get(0));
        Assertions.assertEquals(COSInteger.ZERO, cosArray.get(1));
    }

    @Test
    public void addAllToNonEmptyArrayWithEmptyCollection() throws Exception
    {
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.ZERO);
        List<COSBase> emptyObjectsToAdd = new ArrayList<>();

        cosArray.addAll(emptyObjectsToAdd);

        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertEquals(COSInteger.ZERO, cosArray.get(0));
    }

    @Test
    public void addAllWithNullCollectionThrowsNullPointerException() throws Exception
    {
        COSArray cosArray = new COSArray();
        Collection<COSBase> nullObjectsList = (Collection<COSBase>) null;

        Assertions.assertThrows(NullPointerException.class, () -> cosArray.addAll(nullObjectsList));
    }
}