package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDAnnotationInk_getInkList_Test {

    @Test
    void getInkList_noInkListEntry() throws Exception {
        // Scenario: Verifies that an empty float[][] is returned when the INKLIST entry is missing from the underlying dictionary.
        // Covers branches: Branch 1 (not-taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotationInk instance = new PDAnnotationInk(dictionary);
        // Method calls:
        float[][] result = instance.getInkList();
        // Assertions:
        assertArrayEquals(new float[0][0], result);
    }

    @Test
    void getInkList_emptyInkListArray() throws Exception {
        // Scenario: Verifies that an empty float[][] is returned when the INKLIST entry exists but is an empty COSArray.
        // Covers branches: Branch 1 (taken), Branch 2 (not-taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray inkListArray = new COSArray();
        dictionary.setItem(COSName.INKLIST, inkListArray);
        PDAnnotationInk instance = new PDAnnotationInk(dictionary);
        // Method calls:
        float[][] result = instance.getInkList();
        // Assertions:
        assertArrayEquals(new float[0][0], result);
    }

    @Test
    void getInkList_withValidInkList() throws Exception {
        // Scenario: Verifies that the correct float[][] is returned when the INKLIST entry contains valid COSArray elements.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray inkListArray = new COSArray();
        COSArray path1 = new COSArray();
        path1.add(new COSFloat(10.0f));
        path1.add(new COSFloat(20.0f));
        path1.add(new COSFloat(30.0f));
        path1.add(new COSFloat(40.0f));
        COSArray path2 = new COSArray();
        path2.add(new COSFloat(50.0f));
        path2.add(new COSFloat(60.0f));
        inkListArray.add(path1);
        inkListArray.add(path2);
        dictionary.setItem(COSName.INKLIST, inkListArray);
        PDAnnotationInk instance = new PDAnnotationInk(dictionary);
        // Method calls:
        float[][] result = instance.getInkList();
        // Assertions:
        assertEquals(2, result.length);
        assertArrayEquals(new float[]{10.0f, 20.0f, 30.0f, 40.0f}, result[0], 0.001f);
        assertArrayEquals(new float[]{50.0f, 60.0f}, result[1], 0.001f);
    }

    @Test
    void getInkList_withMixedInkListElements() throws Exception {
        // Scenario: Verifies that non-COSArray elements within the INKLIST are handled by returning empty float arrays for those paths.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken), Branch 3 (not-taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray inkListArray = new COSArray();
        COSArray path1 = new COSArray();
        path1.add(new COSFloat(1.0f));
        path1.add(new COSFloat(2.0f));
        COSString nonArrayElement = new COSString("not an array");
        COSArray path2 = new COSArray();
        path2.add(new COSFloat(3.0f));
        path2.add(new COSFloat(4.0f));
        inkListArray.add(path1);
        inkListArray.add(nonArrayElement);
        inkListArray.add(path2);
        dictionary.setItem(COSName.INKLIST, inkListArray);
        PDAnnotationInk instance = new PDAnnotationInk(dictionary);
        // Method calls:
        float[][] result = instance.getInkList();
        // Assertions:
        assertEquals(3, result.length);
        assertArrayEquals(new float[]{1.0f, 2.0f}, result[0], 0.001f);
        assertArrayEquals(new float[0], result[1]);
        assertArrayEquals(new float[]{3.0f, 4.0f}, result[2], 0.001f);
    }
}