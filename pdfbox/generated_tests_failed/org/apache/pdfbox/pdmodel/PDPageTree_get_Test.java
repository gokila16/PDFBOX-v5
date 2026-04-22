package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;

public class PDPageTree_get_Test {

    @Test
    public void getPageWithNonNullDocument() throws Exception {
        PDDocument document = new PDDocument();

        // To prevent IllegalStateException: "1-based index not found: 1",
        // we need to construct a COSDictionary that represents a page tree with at least one page.
        // Create a dictionary for a single page
        COSDictionary pageDict = new COSDictionary();
        pageDict.setItem(COSName.TYPE, COSName.PAGE);
        // A minimal page also needs a MediaBox. PDRectangle is not in allowed dependencies,
        // so we use a COSArray to represent the MediaBox.
        COSArray mediaBox = new COSArray();
        mediaBox.add(COSInteger.get(0));
        mediaBox.add(COSInteger.get(0));
        mediaBox.add(COSInteger.get(612)); // Standard letter width (8.5 inches * 72 dpi)
        mediaBox.add(COSInteger.get(792)); // Standard letter height (11 inches * 72 dpi)
        pageDict.setItem(COSName.MEDIABOX, mediaBox);

        // Create the Kids array for the root dictionary
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict); // Add the page dictionary to the kids array

        // Create the root dictionary for the PDPageTree (representing the /Pages dictionary)
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        rootDict.setItem(COSName.COUNT, COSInteger.get(1)); // One page in the tree

        PDPageTree pageTree = new PDPageTree(rootDict, document);
        int index = 0; // Now index 0 should be valid

        PDPage actualPage = pageTree.get(index);

        Assertions.assertNotNull(actualPage);
        Assertions.assertEquals(PDPage.class, actualPage.getClass());
    }

    @Test
    public void getPageWithNullDocument() throws Exception {
        // To prevent IllegalStateException: "1-based index not found: 1",
        // we need to construct a COSDictionary that represents a page tree with at least one page.
        // Create a dictionary for a single page
        COSDictionary pageDict = new COSDictionary();
        pageDict.setItem(COSName.TYPE, COSName.PAGE);
        COSArray mediaBox = new COSArray();
        mediaBox.add(COSInteger.get(0));
        mediaBox.add(COSInteger.get(0));
        mediaBox.add(COSInteger.get(612));
        mediaBox.add(COSInteger.get(792));
        pageDict.setItem(COSName.MEDIABOX, mediaBox);

        // Create the Kids array for the root dictionary
        COSArray kidsArray = new COSArray();
        kidsArray.add(pageDict);

        // Create the root dictionary for the PDPageTree
        COSDictionary rootDict = new COSDictionary();
        rootDict.setItem(COSName.TYPE, COSName.PAGES);
        rootDict.setItem(COSName.KIDS, kidsArray);
        rootDict.setItem(COSName.COUNT, COSInteger.get(1)); // One page in the tree

        PDPageTree pageTree = new PDPageTree(rootDict, (PDDocument) null);
        int index = 0; // Now index 0 should be valid

        PDPage actualPage = pageTree.get(index);

        Assertions.assertNotNull(actualPage);
        Assertions.assertEquals(PDPage.class, actualPage.getClass());
    }

    @Test
    public void getPageThrowsIndexOutOfBoundsException() throws Exception {
        PDDocument document = new PDDocument();
        // The original test expected IndexOutOfBoundsException, but the method under test
        // throws IllegalStateException when the 1-based index is not found in the internal structure.
        // An empty COSDictionary ensures that any index will result in "1-based index not found".
        PDPageTree pageTree = new PDPageTree(new COSDictionary(), document);
        int index = 999; // A high index that will not be found

        // Correct the expected exception type from IndexOutOfBoundsException to IllegalStateException.
        Assertions.assertThrows(IllegalStateException.class, () -> pageTree.get(index));
    }

    @Test
    public void getPageThrowsIllegalStateException() throws Exception {
        PDDocument document = new PDDocument();
        // This test already correctly expects IllegalStateException.
        // An empty COSDictionary for the root will cause "1-based index not found: 1"
        // when trying to get index 0 (which becomes internal 1).
        PDPageTree pageTree = new PDPageTree(new COSDictionary(), document);
        int index = 0; // Index 0 on an empty tree will cause IllegalStateException

        Assertions.assertThrows(IllegalStateException.class, () -> pageTree.get(index));
    }
}