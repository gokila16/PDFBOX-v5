package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

public class PDPageTree_getInheritableAttribute_Test {

    @Test
    void directAttributeFound() throws Exception {
        // Scenario: Verifies that if the attribute is found directly in the node, it is returned.
        // Covers branches: Branch 1 (True)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSBase expectedValue = new COSInteger(123);
        node.setItem(key, expectedValue);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    void noAttributeNoParent() throws Exception {
        // Scenario: Verifies that if the attribute is not found in the node and there is no parent, null is returned.
        // Covers branches: Branch 1 (False), Branch 2 (False)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        // node does not have key, and no parent is set
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void noAttributeParentNotPagesType() throws Exception {
        // Scenario: Verifies that if the attribute is not found in the node and the parent exists but is not of type 'PAGES', null is returned.
        // Covers branches: Branch 1 (False), Branch 2 (True), Branch 3 (False)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSDictionary parent = new COSDictionary();
        parent.setItem(COSName.TYPE, new COSName("SomeOtherType"));
        node.setItem(COSName.PARENT, parent);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void attributeInParentPagesType() throws Exception {
        // Scenario: Verifies that if the attribute is not found in the node but is found in a parent of type 'PAGES', the parent's attribute is returned.
        // Covers branches: Branch 1 (False), Branch 2 (True), Branch 3 (True) (initial call); Branch 1 (True) (recursive call)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSBase expectedValue = new COSInteger(456);
        COSDictionary parent = new COSDictionary();
        parent.setItem(COSName.TYPE, COSName.PAGES);
        parent.setItem(key, expectedValue);
        node.setItem(COSName.PARENT, parent);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    void noAttributeInParentPagesTypeNoGrandparent() throws Exception {
        // Scenario: Verifies that if the attribute is not found in the node or its 'PAGES' type parent, and the parent has no grandparent, null is returned.
        // Covers branches: Branch 1 (False), Branch 2 (True), Branch 3 (True) (initial call); Branch 1 (False), Branch 2 (False) (recursive call)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSDictionary parent = new COSDictionary();
        parent.setItem(COSName.TYPE, COSName.PAGES);
        // parent does not have key, and no grandparent is set
        node.setItem(COSName.PARENT, parent);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void attributeInGrandparentPagesType() throws Exception {
        // Scenario: Verifies that if the attribute is found in a 'PAGES' type grandparent after traversing through a 'PAGES' type parent, the grandparent's attribute is returned.
        // Covers branches: Branch 1 (False), Branch 2 (True), Branch 3 (True) (initial call); Branch 1 (False), Branch 2 (True), Branch 3 (True) (first recursive call); Branch 1 (True) (second recursive call)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSBase expectedValue = new COSInteger(789);
        COSDictionary grandparent = new COSDictionary();
        grandparent.setItem(COSName.TYPE, COSName.PAGES);
        grandparent.setItem(key, expectedValue);
        COSDictionary parent = new COSDictionary();
        parent.setItem(COSName.TYPE, COSName.PAGES);
        parent.setItem(COSName.PARENT, grandparent);
        node.setItem(COSName.PARENT, parent);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    void noAttributeInGrandparentNotPagesType() throws Exception {
        // Scenario: Verifies that inheritance stops if a parent in the chain is not of type 'PAGES', and null is returned if the attribute is not found up to that point.
        // Covers branches: Branch 1 (False), Branch 2 (True), Branch 3 (True) (initial call); Branch 1 (False), Branch 2 (True), Branch 3 (False) (first recursive call)
        // Setup:
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSDictionary grandparent = new COSDictionary();
        grandparent.setItem(COSName.TYPE, new COSName("SomeOtherType")); // Not COSName.PAGES
        COSDictionary parent = new COSDictionary();
        parent.setItem(COSName.TYPE, COSName.PAGES);
        parent.setItem(COSName.PARENT, grandparent);
        node.setItem(COSName.PARENT, parent);
        // Method calls:
        COSBase result = PDPageTree.getInheritableAttribute(node, key);
        // Assertions:
        Assertions.assertNull(result);
    }
}