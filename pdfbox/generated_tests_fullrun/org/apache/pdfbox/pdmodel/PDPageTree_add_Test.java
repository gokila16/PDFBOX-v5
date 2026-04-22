package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger; // Added import for COSInteger
import org.apache.pdfbox.pdmodel.PDPage;
// Removed java.util.ArrayList and java.util.List as they are no longer used.

public class PDPageTree_add_Test {

    @Test
    @DisplayName("addPageToSingleLevelTree: Verifies that a page is correctly added to a page tree where the root has no parent, and ancestor counts are updated correctly.")
    void addPageToSingleLevelTree() throws Exception {
        // Setup:
        COSDictionary rootDictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        rootDictionary.setItem(COSName.KIDS, kidsArray);
        // Replaced COSDictionary.setInt with COSDictionary.setItem using COSInteger
        rootDictionary.setItem(COSName.COUNT, COSInteger.get(0));
        // rootDictionary has no parent, so getCOSDictionary(COSName.PARENT, COSName.P) will return null after the first iteration.
        PDPageTree pageTree = new PDPageTree(rootDictionary); // Assuming constructor PDPageTree(COSDictionary)
        COSDictionary pageCOSObject = new COSDictionary();
        PDPage page = new PDPage(pageCOSObject);

        // Method calls:
        pageTree.add(page);

        // Assertions:
        // Replaced COSDictionary.getCOSDictionary with COSDictionary.getDictionaryObject and cast
        COSDictionary actualPageParent = (COSDictionary) pageCOSObject.getDictionaryObject(COSName.PARENT, (COSName) null);
        Assertions.assertSame(rootDictionary, actualPageParent);
        COSArray actualKids = rootDictionary.getCOSArray(COSName.KIDS);
        Assertions.assertSame(kidsArray, actualKids);
        // Replaced ((ArrayList) actualKids).size() check with direct COSArray object checks
        Assertions.assertSame(pageCOSObject, actualKids.getObject(0));
        // Check that size is 1 by asserting that accessing index 1 throws IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualKids.getObject(1));
        // Replaced COSDictionary.getInt with COSDictionary.getLong
        Assertions.assertEquals(1L, rootDictionary.getLong(COSName.COUNT, 0));
    }

    @Test
    @DisplayName("addPageToMultiLevelTree: Verifies that a page is correctly added to a page tree with multiple levels of ancestors, and all ancestor counts are updated.")
    void addPageToMultiLevelTree() throws Exception {
        // Setup:
        COSDictionary grandparentDictionary = new COSDictionary();
        // Replaced COSDictionary.setInt with COSDictionary.setItem using COSInteger
        grandparentDictionary.setItem(COSName.COUNT, COSInteger.get(10));
        COSDictionary parentOfRootDictionary = new COSDictionary();
        parentOfRootDictionary.setItem(COSName.PARENT, grandparentDictionary);
        // Replaced COSDictionary.setInt with COSDictionary.setItem using COSInteger
        parentOfRootDictionary.setItem(COSName.COUNT, COSInteger.get(5));
        COSDictionary rootDictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        rootDictionary.setItem(COSName.KIDS, kidsArray);
        rootDictionary.setItem(COSName.PARENT, parentOfRootDictionary);
        // Replaced COSDictionary.setInt with COSDictionary.setItem using COSInteger
        rootDictionary.setItem(COSName.COUNT, COSInteger.get(0));
        PDPageTree pageTree = new PDPageTree(rootDictionary);
        COSDictionary pageCOSObject = new COSDictionary();
        PDPage page = new PDPage(pageCOSObject);

        // Method calls:
        pageTree.add(page);

        // Assertions:
        // Replaced COSDictionary.getCOSDictionary with COSDictionary.getDictionaryObject and cast
        COSDictionary actualPageParent = (COSDictionary) pageCOSObject.getDictionaryObject(COSName.PARENT, (COSName) null);
        Assertions.assertSame(rootDictionary, actualPageParent);
        COSArray actualKids = rootDictionary.getCOSArray(COSName.KIDS);
        Assertions.assertSame(kidsArray, actualKids);
        // Replaced ((ArrayList) actualKids).size() check with direct COSArray object checks
        Assertions.assertSame(pageCOSObject, actualKids.getObject(0));
        // Check that size is 1 by asserting that accessing index 1 throws IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualKids.getObject(1));
        // Replaced COSDictionary.getInt with COSDictionary.getLong
        Assertions.assertEquals(1L, rootDictionary.getLong(COSName.COUNT, 0));
        Assertions.assertEquals(6L, parentOfRootDictionary.getLong(COSName.COUNT, 0));
        Assertions.assertEquals(11L, grandparentDictionary.getLong(COSName.COUNT, 0));
    }

    @Test
    @DisplayName("addNullPageThrowsNullPointerException: Verifies that adding a null PDPage object throws a NullPointerException.")
    void addNullPageThrowsNullPointerException() throws Exception {
        // Setup:
        COSDictionary rootDictionary = new COSDictionary();
        rootDictionary.setItem(COSName.KIDS, new COSArray());
        PDPageTree pageTree = new PDPageTree(rootDictionary);
        PDPage page = (PDPage) null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> pageTree.add(page));
    }

    @Test
    @DisplayName("addPageWhenRootKidsArrayIsNullThrowsNullPointerException: Verifies that adding a page throws a NullPointerException if the root's KIDS array is not initialized.")
    void addPageWhenRootKidsArrayIsNullThrowsNullPointerException() throws Exception {
        // Setup:
        COSDictionary rootDictionary = new COSDictionary();
        // Do NOT set COSName.KIDS item, so root.getCOSArray(COSName.KIDS) will return null.
        PDPageTree pageTree = new PDPageTree(rootDictionary);
        COSDictionary pageCOSObject = new COSDictionary();
        PDPage page = new PDPage(pageCOSObject);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> pageTree.add(page));
    }
}