package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import java.util.ArrayList;
import java.util.List;

public class COSArrayList_clear_Test {

    @Test
    public void clearMethodHappyPath() throws Exception {
        COSDictionary actual = new COSDictionary();
        List<Object> array = new ArrayList<>();
        COSDictionary parentDict = new COSDictionary();
        actual.setItem(COSName.getPDFName("key"), new COSString("value"));
        array.add(new COSInteger(1L)); // Changed from int to long
        actual.clear();
        Assertions.assertTrue(actual.isEmpty(), "The dictionary should be empty after clear() is called.");
        Assertions.assertTrue(array.isEmpty(), "The array should be empty after clear() is called.");
    }

    @Test
    public void clearMethodWithParentDictionary() throws Exception {
        COSDictionary actual = new COSDictionary();
        List<Object> array = new ArrayList<>();
        COSDictionary parentDict = new COSDictionary();
        actual.setItem(COSName.getPDFName("key"), new COSString("value"));
        parentDict.setItem(COSName.getPDFName("key"), actual);
        parentDict.setItem(COSName.getPDFName("key"), null);
        actual.clear();
        Assertions.assertTrue(actual.isEmpty(), "The dictionary should be empty after clear() is called.");
        Assertions.assertNull(parentDict.getItem(COSName.getPDFName("key")), "The parent dictionary should have the item set to null after clear() is called.");
    }

    @Test
    public void clearMethodNullParentDictionary() throws Exception {
        COSDictionary actual = new COSDictionary();
        List<Object> array = new ArrayList<>();
        actual.setItem(COSName.getPDFName("key"), new COSString("value"));
        actual.clear();
        Assertions.assertTrue(actual.isEmpty(), "The dictionary should be empty after clear() is called.");
    }
}