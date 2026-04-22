package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import java.util.Arrays;

public class PDAnnotationInk_setInkList_Test
{
    @Test
    public void setInkList_nullInkListRemovesEntry() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        // Pre-populate the COSDictionary with an INKLIST entry to ensure removal is tested.
        // Assuming PDAnnotationInk.getCOSObject() is accessible and COSDictionary.setItem() is callable for setup.
        COSDictionary cosObject = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        initialArray.add(new COSArray()); // Add a dummy inner array to ensure the INKLIST entry exists
        cosObject.setItem(COSName.INKLIST, initialArray);
        float[][] inkList = null;

        // Method calls:
        instance.setInkList((float[][]) inkList);

        // Assertions:
        COSDictionary cosObjectAfterCall = instance.getCOSObject();
        Assertions.assertNull(cosObjectAfterCall.getItem(COSName.INKLIST));
    }

    @Test
    public void setInkList_emptyInkListSetsEmptyCOSArray() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkList = new float[][0];

        // Method calls:
        instance.setInkList(inkList);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase inkListBase = cosObject.getItem(COSName.INKLIST);
        Assertions.assertNotNull(inkListBase);
        Assertions.assertTrue(inkListBase instanceof COSArray);
        COSArray outerArray = (COSArray) inkListBase;
        // Assert that the outerArray is empty by trying to access index 0, which should throw IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outerArray.getObject(0));
    }

    @Test
    public void setInkList_singleEmptyPath() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkList = new float[][] { {} };

        // Method calls:
        instance.setInkList(inkList);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase inkListBase = cosObject.getObject(COSName.INKLIST);
        Assertions.assertNotNull(inkListBase);
        Assertions.assertTrue(inkListBase instanceof COSArray);
        COSArray outerArray = (COSArray) inkListBase;
        // Assert that the first element exists and is an empty COSArray.
        COSBase innerBase = outerArray.getObject(0);
        Assertions.assertNotNull(innerBase);
        Assertions.assertTrue(innerBase instanceof COSArray);
        COSArray innerArray = (COSArray) innerBase;
        Assertions.assertEquals(0, innerArray.toFloatArray().length);
        // Assert that there is no second element
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outerArray.getObject(1));
    }

    @Test
    public void setInkList_singleNonEmptyPath() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[] path = {10.0f, 20.0f, 30.0f, 40.0f};
        float[][] inkList = new float[][] { path };

        // Method calls:
        instance.setInkList(inkList);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase inkListBase = cosObject.getObject(COSName.INKLIST);
        Assertions.assertNotNull(inkListBase);
        Assertions.assertTrue(inkListBase instanceof COSArray);
        COSArray outerArray = (COSArray) inkListBase;
        // Assert that the first element exists and its content matches the path.
        COSBase innerBase = outerArray.getObject(0);
        Assertions.assertNotNull(innerBase);
        Assertions.assertTrue(innerBase instanceof COSArray);
        COSArray innerArray = (COSArray) innerBase;
        Assertions.assertArrayEquals(path, innerArray.toFloatArray(), 0.001f);
        // Assert that there is no second element
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outerArray.getObject(1));
    }

    @Test
    public void setInkList_multiplePaths() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[] path1 = {1.1f, 2.2f};
        float[] path2 = {};
        float[] path3 = {3.3f, 4.4f, 5.5f, 6.6f};
        float[][] inkList = new float[][] { path1, path2, path3 };

        // Method calls:
        instance.setInkList(inkList);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase inkListBase = cosObject.getObject(COSName.INKLIST);
        Assertions.assertNotNull(inkListBase);
        Assertions.assertTrue(inkListBase instanceof COSArray);
        COSArray outerArray = (COSArray) inkListBase;
        // Assert that the expected elements exist and their contents match the paths.

        COSBase innerBase1 = outerArray.getObject(0);
        Assertions.assertNotNull(innerBase1);
        Assertions.assertTrue(innerBase1 instanceof COSArray);
        COSArray innerArray1 = (COSArray) innerBase1;
        Assertions.assertArrayEquals(path1, innerArray1.toFloatArray(), 0.001f);

        COSBase innerBase2 = outerArray.getObject(1);
        Assertions.assertNotNull(innerBase2);
        Assertions.assertTrue(innerBase2 instanceof COSArray);
        COSArray innerArray2 = (COSArray) innerBase2;
        Assertions.assertArrayEquals(path2, innerArray2.toFloatArray(), 0.001f);

        COSBase innerBase3 = outerArray.getObject(2);
        Assertions.assertNotNull(innerBase3);
        Assertions.assertTrue(innerBase3 instanceof COSArray);
        COSArray innerArray3 = (COSArray) innerBase3;
        Assertions.assertArrayEquals(path3, innerArray3.toFloatArray(), 0.001f);

        // Assert that there is no fourth element
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outerArray.getObject(3));
    }
}