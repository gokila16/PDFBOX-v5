package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotation;
import org.apache.pdfbox.pdmodel.fdf.FDFDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDictionary_getAnnotations_Test
{
    @Test
    public void getAnnotationsReturnsNullWhenNoAnnotationsEntry() throws IOException
    {
        // Setup: FDFDictionary instance = new FDFDictionary();
        FDFDictionary instance = new FDFDictionary();

        // Method calls: FDFDictionary.getAnnotations()
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions: Assertions.assertNull(List)
        Assertions.assertNull(result);
    }

    @Test
    public void getAnnotationsReturnsEmptyListWhenAnnotationsArrayIsEmpty() throws IOException
    {
        // Setup: FDFDictionary instance = new FDFDictionary();
        //        COSArray emptyArray = new COSArray();
        //        instance.setItem(COSName.ANNOTS, emptyArray);
        FDFDictionary instance = new FDFDictionary();
        COSArray emptyArray = new COSArray();
        instance.setItem(COSName.ANNOTS, emptyArray);

        // Method calls: List<FDFAnnotation> result = FDFDictionary.getAnnotations();
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions: Assertions.assertNotNull(List); Assertions.assertTrue(List.isEmpty()); Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getAnnotationsReturnsListWithOneAnnotationWhenArrayHasOneValidEntry() throws IOException
    {
        // Setup: FDFDictionary instance = new FDFDictionary();
        //        COSArray annotArray = new COSArray();
        //        COSDictionary annotDict = new COSDictionary();
        //        annotArray.add(annotDict);
        //        instance.setItem(COSName.ANNOTS, annotArray);
        FDFDictionary instance = new FDFDictionary();
        COSArray annotArray = new COSArray();
        COSDictionary annotDict = new COSDictionary();
        annotArray.add(annotDict);
        instance.setItem(COSName.ANNOTS, annotArray);

        // Method calls: List<FDFAnnotation> result = FDFDictionary.getAnnotations();
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions: Assertions.assertNotNull(List); Assertions.assertEquals(1, List.size()); Assertions.assertTrue(List.get(0) instanceof FDFAnnotation); Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFAnnotation);
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getAnnotationsReturnsListWithMultipleAnnotationsWhenArrayHasMultipleValidEntries() throws IOException
    {
        // Setup: FDFDictionary instance = new FDFDictionary();
        //        COSArray annotArray = new COSArray();
        //        COSDictionary annotDict1 = new COSDictionary();
        //        COSDictionary annotDict2 = new COSDictionary();
        //        annotArray.add(annotDict1);
        //        annotArray.add(annotDict2);
        //        instance.setItem(COSName.ANNOTS, annotArray);
        FDFDictionary instance = new FDFDictionary();
        COSArray annotArray = new COSArray();
        COSDictionary annotDict1 = new COSDictionary();
        COSDictionary annotDict2 = new COSDictionary();
        annotArray.add(annotDict1);
        annotArray.add(annotDict2);
        instance.setItem(COSName.ANNOTS, annotArray);

        // Method calls: List<FDFAnnotation> result = FDFDictionary.getAnnotations();
        List<FDFAnnotation> result = instance.getAnnotations();

        // Assertions: Assertions.assertNotNull(List); Assertions.assertEquals(2, List.size()); Assertions.assertTrue(List.get(0) instanceof FDFAnnotation); Assertions.assertTrue(List.get(1) instanceof FDFAnnotation); Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFAnnotation);
        Assertions.assertTrue(result.get(1) instanceof FDFAnnotation);
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getAnnotationsThrowsClassCastExceptionWhenArrayContainsInvalidEntry() throws Exception
    {
        // Setup: FDFDictionary instance = new FDFDictionary();
        //        COSArray annotArray = new COSArray();
        //        COSString invalidObject = new COSString("not a dictionary");
        //        annotArray.add(invalidObject);
        //        instance.setItem(COSName.ANNOTS, annotArray);
        FDFDictionary instance = new FDFDictionary();
        COSArray annotArray = new COSArray();
        COSString invalidObject = new COSString("not a dictionary");
        annotArray.add(invalidObject);
        instance.setItem(COSName.ANNOTS, annotArray);

        // Method calls: Assertions.assertThrows(ClassCastException.class, () -> FDFDictionary.getAnnotations());
        // Assertions: Assertions.assertThrows(ClassCastException.class, () -> List);
        Assertions.assertThrows(ClassCastException.class, () -> instance.getAnnotations());
    }
}