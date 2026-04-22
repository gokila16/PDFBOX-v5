package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_toCOSNumberIntegerList_Test
{
    @Test
    public void toCOSNumberIntegerList_emptyArrayReturnsEmptyList() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        // Method calls:
        List<Integer> result = array.toCOSNumberIntegerList();
        // Assertions:
        Assertions.assertEquals(Collections.emptyList(), result);
    }

    @Test
    public void toCOSNumberIntegerList_onlyCOSNumbersReturnsIntegerList() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        array.add(COSNumber.get("10"));
        array.add(COSNumber.get("-5"));
        array.add(COSNumber.get("0"));
        List<Integer> expected = new ArrayList<>();
        expected.add(10);
        expected.add(-5);
        expected.add(0);
        // Method calls:
        List<Integer> result = array.toCOSNumberIntegerList();
        // Assertions:
        Assertions.assertEquals(expected, result);
    }

    @Test
    public void toCOSNumberIntegerList_mixedTypesReturnsIntegerAndNullList() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        array.add(COSNumber.get("100"));
        array.add(new COSString("text"));
        array.add(COSNull.NULL);
        array.add(COSNumber.get("200"));
        array.add(new COSName("Name")); // Corrected line
        List<Integer> expected = new ArrayList<>();
        expected.add(100);
        expected.add(null);
        expected.add(null);
        expected.add(200);
        expected.add(null);
        // Method calls:
        List<Integer> result = array.toCOSNumberIntegerList();
        // Assertions:
        Assertions.assertEquals(expected, result);
    }

    @Test
    public void toCOSNumberIntegerList_onlyNonCOSNumbersReturnsNullList() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        array.add(new COSString("another text"));
        array.add(new COSName("AnotherName")); // Corrected line
        array.add(COSNull.NULL);
        List<Integer> expected = new ArrayList<>();
        expected.add(null);
        expected.add(null);
        expected.add(null);
        // Method calls:
        List<Integer> result = array.toCOSNumberIntegerList();
        // Assertions:
        Assertions.assertEquals(expected, result);
    }
}