package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;

public class COSArray_set_1_Test
{
    @Test
    public void setObjectWhenObjectIsNotNullAndIndexIsValid() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(100)); // Add an initial element to make index 0 valid for set
        COSObjectable objectToSet = COSInteger.get(123);

        // Method calls:
        cosArray.set(0, objectToSet);

        // Assertions:
        COSBase retrievedObject = cosArray.get(0);
        Assertions.assertNotNull(retrievedObject);
        Assertions.assertEquals(COSInteger.get(123), retrievedObject);
    }

    @Test
    public void setNullWhenObjectIsNullAndIndexIsValid() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(100)); // Add an initial element to make index 0 valid for set
        COSObjectable nullObject = (COSObjectable) null;

        // Method calls:
        cosArray.set(0, nullObject);

        // Assertions:
        COSBase retrievedObject = cosArray.get(0);
        Assertions.assertNull(retrievedObject);
    }
}