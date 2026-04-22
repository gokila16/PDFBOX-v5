package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDictionary_getAnnotations_Test
{
    @Test
    public void getAnnotationsReturnsNullWhenNoAnnotationsEntry() throws IOException
    {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        // By default, a new FDFDictionary (which is a COSDictionary) will not have the COSName.ANNOTS entry set,
        // so fdf.getCOSArray(COSName.ANNOTS) will return null.

        // Method calls:
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getAnnotationsReturnsEmptyListWhenEmptyAnnotationsArray() throws IOException
    {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        COSArray emptyAnnotArray = COSArray.ofCOSIntegers(new ArrayList<>());
        instance.setItem(COSName.ANNOTS, emptyAnnotArray);

        // Method calls:
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getAnnotationsThrowsClassCastExceptionWhenArrayContainsNonDictionaryObjects() throws Exception
    {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        List<Integer> integerList = new ArrayList<>();
        integerList.add(1); // Add a non-COSDictionary object
        COSArray nonDictionaryAnnotArray = COSArray.ofCOSIntegers(integerList);
        instance.setItem(COSName.ANNOTS, nonDictionaryAnnotArray);

        // Method calls:
        // The call to getAnnotations() will attempt to cast a COSInteger to COSDictionary,
        // leading to a ClassCastException.
        Assertions.assertThrows(ClassCastException.class, () -> instance.getAnnotations());
    }
}