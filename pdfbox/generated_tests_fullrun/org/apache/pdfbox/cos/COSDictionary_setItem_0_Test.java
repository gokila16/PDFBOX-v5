package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSString;

public class COSDictionary_setItem_0_Test {

    @Test
    public void setItemWithNullValueRemovesItem() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Replaced COSName.getPDFName with a predefined COSName constant
        COSName key = COSName.TYPE; 
        COSString initialValue = new COSString("Initial");
        dict.setItem(key, initialValue);

        // Method calls:
        dict.setItem(key, (COSBase) null);

        // Assertions:
        Assertions.assertFalse(dict.containsKey(key));
    }

    @Test
    public void setItemWithNonDictionaryOrArrayValueStoresDirectly() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Replaced COSName.getPDFName with a predefined COSName constant
        COSName key = COSName.SUBTYPE; 
        COSString value = new COSString("SomeString");

        // Method calls:
        dict.setItem(key, value);

        // Assertions:
        COSBase retrieved = dict.getItem(key);
        Assertions.assertNotNull(retrieved);
        Assertions.assertSame(value, retrieved);
    }
}