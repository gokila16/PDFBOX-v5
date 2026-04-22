package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSArrayList_add_0_Test {

    private COSArray array = new COSArray();
    private COSDictionary parentDict = new COSDictionary();
    private COSName dictKey = COSName.getPDFName("key");
    private COSArrayList actual = new COSArrayList(array, parentDict, dictKey);

    @Test
    public void addValidCOSObject() throws Exception {
        COSObjectable validObject = new COSObjectable() {
            public COSBase getCOSObject() {
                return new COSInteger(1L, false); // Added boolean parameter
            }
        };
        parentDict.setItem(dictKey, array);
        boolean result = actual.add(validObject);
        Assertions.assertTrue(result);
        Assertions.assertEquals(1, array.size());
    }

    @Test
    public void addStringObject() throws Exception {
        String validString = "testString";
        boolean result = actual.add(validString);
        Assertions.assertTrue(result);
        Assertions.assertEquals(1, array.size());
        Assertions.assertEquals(validString, ((COSString) array.get(0)).getString());
    }

    @Test
    public void addNullObject() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> actual.add(null));
    }
}