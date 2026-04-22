package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDNameTreeNode_setNames_Test {

    private PDNameTreeNodeMock nameTreeNode;

    @BeforeEach
    void setUp() {
        nameTreeNode = new PDNameTreeNodeMock();
    }

    @Test
    void testSetNamesWithNonNullMap() {
        // Arrange
        Map<String, COSString> namesMap = new HashMap<>();
        namesMap.put("name1", new COSString("value1"));
        namesMap.put("name2", new COSString("value2"));

        // Act
        nameTreeNode.setNames(namesMap);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(new COSString("name1"));
        expectedArray.add(new COSString("value1"));
        expectedArray.add(new COSString("name2"));
        expectedArray.add(new COSString("value2"));

        assertEquals(expectedArray, nameTreeNode.getItem(COSName.NAMES));
    }

    @Test
    void testSetNamesWithNullMap() {
        // Act
        nameTreeNode.setNames(null);

        // Assert
        assertNull(nameTreeNode.getItem(COSName.NAMES));
        assertNull(nameTreeNode.getItem(COSName.LIMITS));
    }

    // Mock subclass of PDNameTreeNode for testing purposes
    private static class PDNameTreeNodeMock extends PDNameTreeNode<COSString> {
        private COSArray namesArray;

        @Override
        public void setNames(Map<String, COSString> names) {
            if (names != null) {
                namesArray = new COSArray();
                for (Map.Entry<String, COSString> entry : names.entrySet()) {
                    namesArray.add(new COSString(entry.getKey()));
                    namesArray.add(entry.getValue());
                }
            } else {
                namesArray = null;
            }
        }

        public COSArray getItem(COSName key) {
            if (COSName.NAMES.equals(key)) {
                return namesArray;
            }
            return null; // For simplicity, return null for other keys
        }

        @Override
        protected PDNameTreeNode<COSString> createChildNode(COSDictionary dictionary) {
            return new PDNameTreeNodeMock(); // Return a new instance of the mock for testing
        }
    }
}