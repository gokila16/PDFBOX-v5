package org.apache.pdfbox.cos;

import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;

public class COSArray_remove_1_Test
{
    @Test
    void removeExistingElement() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        org.apache.pdfbox.cos.COSString element2 = new org.apache.pdfbox.cos.COSString("value2");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        initialList.add(element2);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);
        int initialSize = cosArray.size();

        // Method calls:
        boolean result = cosArray.remove(element1);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertTrue(result);
        org.junit.jupiter.api.Assertions.assertEquals(initialSize - 1, cosArray.size());
        org.junit.jupiter.api.Assertions.assertFalse(new java.util.ArrayList<>(cosArray.toList()).contains(element1));
    }

    @Test
    void removeNonExistingElement() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        org.apache.pdfbox.cos.COSString element2 = new org.apache.pdfbox.cos.COSString("value2");
        org.apache.pdfbox.cos.COSString nonExistingElement = new org.apache.pdfbox.cos.COSString("nonExisting");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        initialList.add(element2);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);
        int initialSize = cosArray.size();

        // Method calls:
        boolean result = cosArray.remove(nonExistingElement);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertFalse(result);
        org.junit.jupiter.api.Assertions.assertEquals(initialSize, cosArray.size());
        org.junit.jupiter.api.Assertions.assertTrue(new java.util.ArrayList<>(cosArray.toList()).contains(element1));
        org.junit.jupiter.api.Assertions.assertTrue(new java.util.ArrayList<>(cosArray.toList()).contains(element2));
    }

    @Test
    void removeNullElementWhenPresent() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        initialList.add(null);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);
        int initialSize = cosArray.size();

        // Method calls:
        boolean result = cosArray.remove((org.apache.pdfbox.cos.COSBase) null);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertTrue(result);
        org.junit.jupiter.api.Assertions.assertEquals(initialSize - 1, cosArray.size());
        org.junit.jupiter.api.Assertions.assertFalse(new java.util.ArrayList<>(cosArray.toList()).contains(null));
    }

    @Test
    void removeNullElementWhenNotPresent() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);
        int initialSize = cosArray.size();

        // Method calls:
        boolean result = cosArray.remove((org.apache.pdfbox.cos.COSBase) null);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertFalse(result);
        org.junit.jupiter.api.Assertions.assertEquals(initialSize, cosArray.size());
        org.junit.jupiter.api.Assertions.assertTrue(new java.util.ArrayList<>(cosArray.toList()).contains(element1));
    }

    @Test
    void removeOnlyElement() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);

        // Method calls:
        boolean result = cosArray.remove(element1);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertTrue(result);
        org.junit.jupiter.api.Assertions.assertEquals(0, cosArray.size());
        org.junit.jupiter.api.Assertions.assertFalse(new java.util.ArrayList<>(cosArray.toList()).contains(element1));
    }

    @Test
    void removeElementFromEmptyArray() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);

        // Method calls:
        boolean result = cosArray.remove(element1);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertFalse(result);
        org.junit.jupiter.api.Assertions.assertEquals(0, cosArray.size());
    }

    @Test
    void removeFirstOfDuplicateElements() throws Exception
    {
        // Setup:
        org.apache.pdfbox.cos.COSString element1 = new org.apache.pdfbox.cos.COSString("value1");
        org.apache.pdfbox.cos.COSString element2 = new org.apache.pdfbox.cos.COSString("value2");
        java.util.List<org.apache.pdfbox.cos.COSBase> initialList = new java.util.ArrayList<>();
        initialList.add(element1);
        initialList.add(element1); // Duplicate
        initialList.add(element2);
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray(initialList);
        int initialSize = cosArray.size();

        // Method calls:
        boolean result = cosArray.remove(element1);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertTrue(result);
        org.junit.jupiter.api.Assertions.assertEquals(initialSize - 1, cosArray.size());
        org.junit.jupiter.api.Assertions.assertTrue(new java.util.ArrayList<>(cosArray.toList()).contains(element1)); // Still contains one instance of element1
        org.junit.jupiter.api.Assertions.assertTrue(new java.util.ArrayList<>(cosArray.toList()).contains(element2));
    }
}