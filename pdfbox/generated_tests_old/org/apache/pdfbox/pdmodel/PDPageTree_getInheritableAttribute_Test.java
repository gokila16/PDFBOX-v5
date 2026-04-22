package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDPageTree_getInheritableAttribute_Test {

    @Test
    public void testGetInheritableAttribute_ReturnsValueFromNode() {
        // Arrange
        COSDictionary node = new COSDictionary();
        COSName key = COSName.get("Key");
        COSBase expectedValue = COSName.get("Value"); // Using COSName for simplicity
        node.setItem(key, expectedValue);

        // Act
        COSBase actualValue = PDPageTree.getInheritableAttribute(node, key);

        // Assert
        assertEquals(expectedValue, actualValue, "The value returned should match the value set in the node.");
    }

    @Test
    public void testGetInheritableAttribute_ReturnsValueFromParent() {
        // Arrange
        COSDictionary parentNode = new COSDictionary();
        COSName parentKey = COSName.get("Key");
        COSBase parentValue = COSName.get("ParentValue"); // Using COSName for simplicity
        parentNode.setItem(parentKey, parentValue);
        parentNode.setItem(COSName.TYPE, COSName.PAGES);

        COSDictionary childNode = new COSDictionary();
        childNode.setItem(COSName.PARENT, parentNode);

        // Act
        COSBase actualValue = PDPageTree.getInheritableAttribute(childNode, parentKey);

        // Assert
        assertEquals(parentValue, actualValue, "The value should be inherited from the parent node.");
    }

    @Test
    public void testGetInheritableAttribute_ReturnsNullWhenKeyNotFound() {
        // Arrange
        COSDictionary node = new COSDictionary();
        COSName key = COSName.get("NonExistentKey");

        // Act
        COSBase actualValue = PDPageTree.getInheritableAttribute(node, key);

        // Assert
        assertNull(actualValue, "The value should be null when the key does not exist in the node or parent.");
    }

    @Test
    public void testGetInheritableAttribute_ReturnsNullWhenNoParent() {
        // Arrange
        COSDictionary node = new COSDictionary();
        COSName key = COSName.get("Key");

        // Act
        COSBase actualValue = PDPageTree.getInheritableAttribute(node, key);

        // Assert
        assertNull(actualValue, "The value should be null when there is no parent and the key does not exist.");
    }
}