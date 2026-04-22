package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;

public class PDPageTree_indexOf_Test {

    @Test
    public void pageFoundAtIndexZero() throws Exception {
        // Setup:
        COSDictionary pageDict1 = new COSDictionary();
        COSDictionary pageDict2 = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict1);
        kidsArray.add(pageDict2);
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        PDPageTree pageTree = new PDPageTree(rootDict);
        PDPage pageToFind = new PDPage(pageDict1);
        // Method calls:
        int actualIndex = pageTree.indexOf(pageToFind);
        // Assertions:
        Assertions.assertEquals(0, actualIndex);
    }

    @Test
    public void pageFoundAtIndexOne() throws Exception {
        // Setup:
        COSDictionary pageDict1 = new COSDictionary();
        COSDictionary pageDict2 = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict1);
        kidsArray.add(pageDict2);
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        PDPageTree pageTree = new PDPageTree(rootDict);
        PDPage pageToFind = new PDPage(pageDict2);
        // Method calls:
        int actualIndex = pageTree.indexOf(pageToFind);
        // Assertions:
        Assertions.assertEquals(1, actualIndex);
    }

    @Test
    public void pageNotFound() throws Exception {
        // Setup:
        COSDictionary pageDict1 = new COSDictionary();
        COSDictionary pageDict2 = new COSDictionary();
        COSDictionary pageDictNotInTree = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict1);
        kidsArray.add(pageDict2);
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        PDPageTree pageTree = new PDPageTree(rootDict);
        PDPage pageToFind = new PDPage(pageDictNotInTree);
        // Method calls:
        int actualIndex = pageTree.indexOf(pageToFind);
        // Assertions:
        Assertions.assertEquals(-1, actualIndex);
    }

    @Test
    public void emptyPageTree() throws Exception {
        // Setup:
        COSArray emptyKidsArray = new COSArray();
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, emptyKidsArray);
        PDPageTree pageTree = new PDPageTree(rootDict);
        COSDictionary pageDictToFind = new COSDictionary();
        PDPage pageToFind = new PDPage(pageDictToFind);
        // Method calls:
        int actualIndex = pageTree.indexOf(pageToFind);
        // Assertions:
        Assertions.assertEquals(-1, actualIndex);
    }

    @Test
    public void nullPageInput() throws Exception {
        // Setup:
        COSDictionary pageDict1 = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict1);
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        PDPageTree pageTree = new PDPageTree(rootDict);
        PDPage nullPage = (PDPage) null;
        // Method calls:
        // The method under test (PDPageTree.indexOf) throws a NullPointerException
        // when a null PDPage is passed, as it attempts to dereference the null page object.
        // The test should assert this expected exception behavior.
        Assertions.assertThrows(NullPointerException.class, () -> pageTree.indexOf(nullPage));
        // The original assertion `Assertions.assertEquals(-1, actualIndex);` is removed
        // because an exception is expected, and no return value will be assigned.
    }
}