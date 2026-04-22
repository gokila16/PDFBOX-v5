package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSArray_add_1_Test
{
    @Test
    public void addNonNullCOSObjectable() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        COSArray objectToAdd = new COSArray();
        COSBase expectedBase = objectToAdd.getCOSObject();

        // Method calls:
        cosArray.add(objectToAdd);

        // Assertions:
        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(expectedBase, cosArray.get(0));
    }

    @Test
    public void addNullCOSObjectable() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectable objectToAdd = (COSObjectable) null;

        // Method calls:
        cosArray.add(objectToAdd);

        // Assertions:
        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertNull(cosArray.get(0));
    }
}