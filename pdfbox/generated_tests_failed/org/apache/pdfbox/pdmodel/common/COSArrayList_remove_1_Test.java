package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArrayList_remove_1_Test // Class name corrected as per constraint 1
{
    @Test
    public void removeThrowsUnsupportedOperationExceptionWhenFiltered() throws Exception
    {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName cosName = COSName.getPDFName("SomeKey");
        COSArray cosArray = new COSArray();
        cosDictionary.setItem(cosName, cosArray);
        COSArrayList cosArrayList = new COSArrayList(cosDictionary, cosName);

        // Method calls:
        // The call is inside the assertThrows lambda.

        // Assertions:
        Assertions.assertThrows(UnsupportedOperationException.class, () -> cosArrayList.remove(0));
    }

    @Test
    public void removeElementFromUnfilteredList() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        // Fix for lines 37, 38, 39: COSInteger constructor now requires a boolean argument (e.g., 'false' for non-direct objects)
        COSInteger element1 = new COSInteger(10L, false);
        COSInteger element2 = new COSInteger(20L, false);
        COSInteger element3 = new COSInteger(30L, false);
        cosArray.add(element1);
        cosArray.add(element2);
        cosArray.add(element3);
        List<COSBase> actualList = new ArrayList<COSBase>();
        actualList.add(element1);
        actualList.add(element2);
        actualList.add(element3);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        int indexToRemove = 1;

        // Method calls:
        COSBase removedElement = cosArrayList.remove(indexToRemove);

        // Assertions:
        Assertions.assertSame(element2, removedElement);
        Assertions.assertEquals(2, cosArrayList.size());
        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertEquals(2, actualList.size());
        // Fix for lines 51, 52: Remove redundant (COSBase) cast. COSArray.get(int) already returns COSBase.
        Assertions.assertSame(element1, cosArray.get(0));
        Assertions.assertSame(element3, cosArray.get(1));
        Assertions.assertSame(element1, actualList.get(0));
        Assertions.assertSame(element3, actualList.get(1));
    }
}