package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The FDFAnnotationInk class and its dependencies (COSDictionary, COSArray, COSName, COSBase, COSFloat)
// are assumed to be available in the org.apache.pdfbox library and are not redefined here,
// as per hard rule #5 and #6.
// For compilation purposes, if not running within the full PDFBox project,
// these classes would need to be on the classpath.

public class FDFAnnotationInk_getInkList_Test {

    @Test
    public void getInkList_returnsNull_whenInkListIsNotSet() throws Exception {
        // Scenario: The internal COSDictionary (annot) does not contain an entry for COSName.INKLIST,
        // causing annot.getCOSArray(COSName.INKLIST) to return null.
        // Covers branches: Branch 1 (array is null)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        // Assuming that a newly constructed FDFAnnotationInk instance, without calling setInkList,
        // will have its internal 'annot' COSDictionary not containing COSName.INKLIST,
        // thus leading to annot.getCOSArray(COSName.INKLIST) returning null.
        // Method calls:
        List<float[]> result = instance.getInkList();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getInkList_returnsEmptyList_whenInkListIsEmpty() throws Exception {
        // Scenario: The internal COSDictionary (annot) contains an empty COSArray for COSName.INKLIST.
        // Covers branches: Branch 1 (array is not null), Branch 2 (loop does not execute)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> emptyInkList = new ArrayList<>();
        // Assuming FDFAnnotationInk has a public setInkList method as hinted by Javadoc,
        // which correctly sets the internal 'annot' COSDictionary with an empty COSArray for COSName.INKLIST.
        instance.setInkList(emptyInkList);
        // Method calls:
        List<float[]> result = instance.getInkList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getInkList_returnsListWithSinglePath_whenInkListHasOneEntry() throws Exception {
        // Scenario: The internal COSDictionary (annot) contains a COSArray with one COSArray entry for COSName.INKLIST.
        // Covers branches: Branch 1 (array is not null), Branch 2 (loop executes)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        float[] path1 = {1.0f, 2.0f, 3.0f, 4.0f};
        List<float[]> inkList = new ArrayList<>();
        inkList.add(path1);
        // Assuming FDFAnnotationInk has a public setInkList method as hinted by Javadoc,
        // which correctly sets the internal 'annot' COSDictionary with a COSArray containing path1.
        instance.setInkList(inkList);
        // Method calls:
        List<float[]> result = instance.getInkList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertArrayEquals(path1, result.get(0));
    }

    @Test
    public void getInkList_returnsListWithMultiplePaths_whenInkListHasMultipleEntries() throws Exception {
        // Scenario: The internal COSDictionary (annot) contains a COSArray with multiple COSArray entries for COSName.INKLIST.
        // Covers branches: Branch 1 (array is not null), Branch 2 (loop executes)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        float[] path1 = {1.0f, 2.0f};
        float[] path2 = {5.0f, 6.0f, 7.0f};
        List<float[]> inkList = new ArrayList<>();
        inkList.add(path1);
        inkList.add(path2);
        // Assuming FDFAnnotationInk has a public setInkList method as hinted by Javadoc,
        // which correctly sets the internal 'annot' COSDictionary with a COSArray containing path1 and path2.
        instance.setInkList(inkList);
        // Method calls:
        List<float[]> result = instance.getInkList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertArrayEquals(path1, result.get(0));
        Assertions.assertArrayEquals(path2, result.get(1));
    }
}