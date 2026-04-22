package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger; // Added import for COSInteger
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDPageTree_remove_Test {

    @Test
    public void removePageAtValidIndex() throws Exception {
        // Scenario: Removes a page from a PDPageTree at a valid, zero-based index.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary root = new COSDictionary();
        root.setName(COSName.TYPE, COSName.PAGES.getName());

        COSArray kids = new COSArray();
        COSDictionary page1 = new COSDictionary();
        page1.setName(COSName.TYPE, COSName.PAGE.getName());
        kids.add(page1);

        COSDictionary page2 = new COSDictionary();
        page2.setName(COSName.TYPE, COSName.PAGE.getName());
        kids.add(page2);

        COSDictionary page3 = new COSDictionary();
        page3.setName(COSName.TYPE, COSName.PAGE.getName());
        kids.add(page3);

        root.setItem(COSName.KIDS, kids);
        root.setItem(COSName.COUNT, COSInteger.get(kids.size())); // Corrected: Replaced setInt with setItem and COSInteger

        PDPageTree tree = new PDPageTree(root);
        int initialSize = tree.getCount();
        int indexToRemove = 1; // Index of a middle page

        // Method calls:
        tree.remove(indexToRemove);

        // Assertions:
        assertEquals(initialSize - 1, tree.getCount());
        // Further assertions to verify the specific page is gone and others are shifted
        // would require methods to inspect the tree's content (e.g., getPage(int index)),
        // which are not provided in the DEPENDENCY SIGNATURES or METHOD UNDER TEST context.
        // Therefore, only size change can be asserted meaningfully.
    }

    @Test
    public void removePageAtNegativeIndexThrowsNullPointerException() throws Exception {
        // Scenario: Attempts to remove a page using a negative index, expecting a NullPointerException.
        // Covers branches: Branch 1 (path where `node` is `null`)
        // Setup:
        COSDictionary root = new COSDictionary();
        root.setName(COSName.TYPE, COSName.PAGES.getName());
        COSArray kids = new COSArray();
        COSDictionary page1 = new COSDictionary();
        page1.setName(COSName.TYPE, COSName.PAGE.getName());
        kids.add(page1);
        root.setItem(COSName.KIDS, kids);
        root.setItem(COSName.COUNT, COSInteger.get(kids.size())); // Corrected: Replaced setInt with setItem and COSInteger

        PDPageTree tree = new PDPageTree(root);
        int initialSize = tree.getCount();
        int negativeIndex = -1;

        // Method calls:
        assertThrows(NullPointerException.class, () -> tree.remove(negativeIndex));

        // Assertions:
        assertEquals(initialSize, tree.getCount()); // Verify tree state is unchanged
    }

    @Test
    public void removePageAtIndexOutOfBoundsThrowsNullPointerException() throws Exception {
        // Scenario: Attempts to remove a page using an index greater than or equal to the tree's size, expecting a NullPointerException.
        // Covers branches: Branch 1 (path where `node` is `null`)
        // Setup:
        COSDictionary root = new COSDictionary();
        root.setName(COSName.TYPE, COSName.PAGES.getName());
        COSArray kids = new COSArray();
        COSDictionary page1 = new COSDictionary();
        page1.setName(COSName.TYPE, COSName.PAGE.getName());
        kids.add(page1);
        root.setItem(COSName.KIDS, kids);
        root.setItem(COSName.COUNT, COSInteger.get(kids.size())); // Corrected: Replaced setInt with setItem and COSInteger

        PDPageTree tree = new PDPageTree(root);
        int initialSize = tree.getCount();
        int outOfBoundsIndex = initialSize; // Index equal to size, or greater (e.g., initialSize + 5)

        // Method calls:
        assertThrows(NullPointerException.class, () -> tree.remove(outOfBoundsIndex));

        // Assertions:
        assertEquals(initialSize, tree.getCount()); // Verify tree state is unchanged
    }
}