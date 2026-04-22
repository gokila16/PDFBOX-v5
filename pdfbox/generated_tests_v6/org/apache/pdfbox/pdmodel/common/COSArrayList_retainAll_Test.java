package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;
import java.util.Collection;

public class COSArrayList_retainAll_Test {

    @Test
    public void retainAllWithValidCollection() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(1));
        cosArray.add(COSInteger.get(2));
        cosArray.add(COSInteger.get(3));
        
        Collection<COSBase> validCollection = new ArrayList<>();
        validCollection.add(COSInteger.get(2));
        validCollection.add(COSInteger.get(3));
        
        boolean result = cosArray.retainAll(validCollection);
        
        Assertions.assertTrue(result);
        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertTrue(cosArray.contains(COSInteger.get(2)));
        Assertions.assertTrue(cosArray.contains(COSInteger.get(3)));
        Assertions.assertFalse(cosArray.contains(COSInteger.get(1)));
    }

    @Test
    public void retainAllWithEmptyCollection() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(1));
        cosArray.add(COSInteger.get(2));
        cosArray.add(COSInteger.get(3));
        
        Collection<COSBase> emptyCollection = new ArrayList<>();
        
        boolean result = cosArray.retainAll(emptyCollection);
        
        Assertions.assertFalse(result);
        Assertions.assertEquals(3, cosArray.size());
    }

    @Test
    public void retainAllWithNullCollection() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(1));
        cosArray.add(COSInteger.get(2));
        cosArray.add(COSInteger.get(3));
        
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.retainAll((Collection<?>) null));
    }
}