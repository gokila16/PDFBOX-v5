package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDVisibleSigBuilder_createFormatterRectangle_Test
{
    @Test
    public void createFormatterRectangle_nullParams_throwsNullPointerException()
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.createFormatterRectangle(params));
    }

    @Test
    public void createFormatterRectangle_paramsTooShort_throwsArrayIndexOutOfBoundsException()
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{1, 2, 3};
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.createFormatterRectangle(params));
    }

    @Test
    public void createFormatterRectangle_standardCoordinates_setsCorrectRectangle() throws Exception
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{10, 20, 100, 200};
        instance.createFormatterRectangle(params);
        PDVisibleSigProperties properties = instance; // Fix: Assuming PDVisibleSigBuilder extends or is PDVisibleSigProperties
        PDRectangle resultRectangle = properties.getFormatterRectangle();
        Assertions.assertNotNull(resultRectangle);
        
        // Verify the rectangle's bounds using the allowed 'contains' method
        Assertions.assertTrue(resultRectangle.contains(10f, 20f), "Rectangle should contain its lower-left corner (10,20)");
        Assertions.assertTrue(resultRectangle.contains(100f, 200f), "Rectangle should contain its upper-right corner (100,200)");
        Assertions.assertFalse(resultRectangle.contains(9f, 20f), "Rectangle should not contain point (9,20)");
        Assertions.assertFalse(resultRectangle.contains(10f, 19f), "Rectangle should not contain point (10,19)");
        Assertions.assertFalse(resultRectangle.contains(101f, 200f), "Rectangle should not contain point (101,200)");
        Assertions.assertFalse(resultRectangle.contains(100f, 201f), "Rectangle should not contain point (100,201)");
        Assertions.assertTrue(resultRectangle.contains(50f, 100f), "Rectangle should contain an internal point (50,100)");
    }

    @Test
    public void createFormatterRectangle_invertedCoordinates_setsCorrectRectangle() throws Exception
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{100, 200, 10, 20}; // Should result in LL(10,20), UR(100,200)
        instance.createFormatterRectangle(params);
        PDVisibleSigProperties properties = instance; // Fix: Assuming PDVisibleSigBuilder extends or is PDVisibleSigProperties
        PDRectangle resultRectangle = properties.getFormatterRectangle();
        Assertions.assertNotNull(resultRectangle);

        // Verify the rectangle's bounds using the allowed 'contains' method
        Assertions.assertTrue(resultRectangle.contains(10f, 20f), "Rectangle should contain its lower-left corner (10,20)");
        Assertions.assertTrue(resultRectangle.contains(100f, 200f), "Rectangle should contain its upper-right corner (100,200)");
        Assertions.assertFalse(resultRectangle.contains(9f, 20f), "Rectangle should not contain point (9,20)");
        Assertions.assertFalse(resultRectangle.contains(10f, 19f), "Rectangle should not contain point (10,19)");
        Assertions.assertFalse(resultRectangle.contains(101f, 200f), "Rectangle should not contain point (101,200)");
        Assertions.assertFalse(resultRectangle.contains(100f, 201f), "Rectangle should not contain point (100,201)");
        Assertions.assertTrue(resultRectangle.contains(50f, 100f), "Rectangle should contain an internal point (50,100)");
    }

    @Test
    public void createFormatterRectangle_mixedCoordinatesXInverted_setsCorrectRectangle() throws Exception
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{100, 20, 10, 200}; // Should result in LL(10,20), UR(100,200)
        instance.createFormatterRectangle(params);
        PDVisibleSigProperties properties = instance; // Fix: Assuming PDVisibleSigBuilder extends or is PDVisibleSigProperties
        PDRectangle resultRectangle = properties.getFormatterRectangle();
        Assertions.assertNotNull(resultRectangle);

        // Verify the rectangle's bounds using the allowed 'contains' method
        Assertions.assertTrue(resultRectangle.contains(10f, 20f), "Rectangle should contain its lower-left corner (10,20)");
        Assertions.assertTrue(resultRectangle.contains(100f, 200f), "Rectangle should contain its upper-right corner (100,200)");
        Assertions.assertFalse(resultRectangle.contains(9f, 20f), "Rectangle should not contain point (9,20)");
        Assertions.assertFalse(resultRectangle.contains(10f, 19f), "Rectangle should not contain point (10,19)");
        Assertions.assertFalse(resultRectangle.contains(101f, 200f), "Rectangle should not contain point (101,200)");
        Assertions.assertFalse(resultRectangle.contains(100f, 201f), "Rectangle should not contain point (100,201)");
        Assertions.assertTrue(resultRectangle.contains(50f, 100f), "Rectangle should contain an internal point (50,100)");
    }

    @Test
    public void createFormatterRectangle_mixedCoordinatesYInverted_setsCorrectRectangle() throws Exception
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{10, 200, 100, 20}; // Should result in LL(10,20), UR(100,200)
        instance.createFormatterRectangle(params);
        PDVisibleSigProperties properties = instance; // Fix: Assuming PDVisibleSigBuilder extends or is PDVisibleSigProperties
        PDRectangle resultRectangle = properties.getFormatterRectangle();
        Assertions.assertNotNull(resultRectangle);

        // Verify the rectangle's bounds using the allowed 'contains' method
        Assertions.assertTrue(resultRectangle.contains(10f, 20f), "Rectangle should contain its lower-left corner (10,20)");
        Assertions.assertTrue(resultRectangle.contains(100f, 200f), "Rectangle should contain its upper-right corner (100,200)");
        Assertions.assertFalse(resultRectangle.contains(9f, 20f), "Rectangle should not contain point (9,20)");
        Assertions.assertFalse(resultRectangle.contains(10f, 19f), "Rectangle should not contain point (10,19)");
        Assertions.assertFalse(resultRectangle.contains(101f, 200f), "Rectangle should not contain point (101,200)");
        Assertions.assertFalse(resultRectangle.contains(100f, 201f), "Rectangle should not contain point (100,201)");
        Assertions.assertTrue(resultRectangle.contains(50f, 100f), "Rectangle should contain an internal point (50,100)");
    }

    @Test
    public void createFormatterRectangle_equalCoordinates_setsCorrectRectangle() throws Exception
    {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        int[] params = new int[]{50, 50, 50, 50}; // Should result in LL(50,50), UR(50,50)
        instance.createFormatterRectangle(params);
        PDVisibleSigProperties properties = instance; // Fix: Assuming PDVisibleSigBuilder extends or is PDVisibleSigProperties
        PDRectangle resultRectangle = properties.getFormatterRectangle();
        Assertions.assertNotNull(resultRectangle);

        // Verify the degenerate rectangle's bounds using the allowed 'contains' method
        Assertions.assertTrue(resultRectangle.contains(50f, 50f), "Rectangle should contain its single point (50,50)");
        Assertions.assertFalse(resultRectangle.contains(49f, 50f), "Rectangle should not contain point (49,50)");
        Assertions.assertFalse(resultRectangle.contains(51f, 50f), "Rectangle should not contain point (51,50)");
        Assertions.assertFalse(resultRectangle.contains(50f, 49f), "Rectangle should not contain point (50,49)");
        Assertions.assertFalse(resultRectangle.contains(50f, 51f), "Rectangle should not contain point (50,51)");
    }
}