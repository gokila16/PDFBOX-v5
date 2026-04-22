package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;
import org.apache.pdfbox.pdmodel.common.COSObjectable; // COSObjectable is in the same package, so it's accessible without explicit import if not listed.
import org.apache.pdfbox.pdmodel.common.COSArrayList; // COSArrayList is in the same package, so it's accessible without explicit import if not listed.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDNameTreeNode_getKids_Test {

    // New dummy class to satisfy the generic type T for PDNameTreeNode.
    // PDNameTreeNode expects T to extend COSObjectable.
    static class TestPDObject implements COSObjectable {
        private final COSDictionary dictionary;

        public TestPDObject(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }

        @Override
        public COSDictionary getCOSObject() {
            return dictionary;
        }
    }

    // Inner class for testing purposes, assuming PDNameTreeNode has a protected createChildNode method
    // and a constructor PDNameTreeNode(COSDictionary dictionary) that sets its internal 'node' field.
    // Changed generic type T to TestPDObject to satisfy the bounds of PDNameTreeNode<T extends COSObjectable>.
    static class TestPDNameTreeNode extends PDNameTreeNode<TestPDObject> {
        private final COSDictionary internalDictionary;
        private final List<COSDictionary> dictionariesPassedToCreateChildNode = new ArrayList<>();

        public TestPDNameTreeNode(COSDictionary dictionary) {
            super(dictionary);
            this.internalDictionary = dictionary;
        }

        @Override
        protected PDNameTreeNode<TestPDObject> createChildNode(COSDictionary cosDictionary) {
            dictionariesPassedToCreateChildNode.add(cosDictionary);
            // Removed explicit generic type argument <> as it's inferred from the class declaration
            return new TestPDNameTreeNode(cosDictionary);
        }

        @Override // Added this method to satisfy the abstract method requirement from PDNameTreeNode
        protected TestPDObject convertCOSToPD(COSBase base) {
            // For this test, we provide a minimal implementation.
            // The getKids() method does not directly use convertCOSToPD for its return value.
            if (base instanceof COSDictionary) {
                return new TestPDObject((COSDictionary) base);
            }
            return null; // Or throw an UnsupportedOperationException if this path is not expected.
        }

        public COSDictionary getInternalDictionary() {
            return internalDictionary;
        }

        public List<COSDictionary> getDictionariesPassedToCreateChildNode() {
            return dictionariesPassedToCreateChildNode;
        }
    }

    @Test
    void getKidsReturnsNullWhenNoKidsArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Changed generic type from String to TestPDObject
        PDNameTreeNode<TestPDObject> node = new TestPDNameTreeNode(dictionary);

        // Method calls:
        List<PDNameTreeNode<TestPDObject>> result = node.getKids();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getKidsReturnsEmptyListWhenKidsArrayIsEmpty() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        dictionary.setItem(COSName.KIDS, kidsArray);
        // Changed generic type from String to TestPDObject
        TestPDNameTreeNode node = new TestPDNameTreeNode(dictionary);

        // Method calls:
        List<PDNameTreeNode<TestPDObject>> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList); // Verify the specific return type
        assertEquals(0, node.getDictionariesPassedToCreateChildNode().size()); // Verify createChildNode was not called
    }

    @Test
    void getKidsReturnsListOfOneChildWhenKidsArrayHasOneElement() throws Exception {
        // Setup:
        COSDictionary childDict = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add((COSBase) childDict);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.KIDS, kidsArray);
        // Changed generic type from String to TestPDObject
        TestPDNameTreeNode node = new TestPDNameTreeNode(dictionary);

        // Method calls:
        List<PDNameTreeNode<TestPDObject>> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList);
        // Changed generic type from String to TestPDObject
        PDNameTreeNode<TestPDObject> childNode = result.get(0);
        assertNotNull(childNode);
        assertTrue(childNode instanceof TestPDNameTreeNode);
        // Changed generic type from String to TestPDObject in cast
        assertEquals(childDict, ((TestPDNameTreeNode) childNode).getInternalDictionary());
        assertEquals(1, node.getDictionariesPassedToCreateChildNode().size());
        assertSame(childDict, node.getDictionariesPassedToCreateChildNode().get(0));
    }

    @Test
    void getKidsReturnsListOfMultipleChildrenWhenKidsArrayHasMultipleElements() throws Exception {
        // Setup:
        COSDictionary childDict1 = new COSDictionary();
        COSDictionary childDict2 = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add((COSBase) childDict1);
        kidsArray.add((COSBase) childDict2);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.KIDS, kidsArray);
        // Changed generic type from String to TestPDObject
        TestPDNameTreeNode node = new TestPDNameTreeNode(dictionary);

        // Method calls:
        List<PDNameTreeNode<TestPDObject>> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList);
        // Changed generic type from String to TestPDObject
        PDNameTreeNode<TestPDObject> childNode1 = result.get(0);
        // Changed generic type from String to TestPDObject
        PDNameTreeNode<TestPDObject> childNode2 = result.get(1);
        assertNotNull(childNode1);
        assertNotNull(childNode2);
        assertTrue(childNode1 instanceof TestPDNameTreeNode);
        assertTrue(childNode2 instanceof TestPDNameTreeNode);
        // Changed generic type from String to TestPDObject in cast
        assertEquals(childDict1, ((TestPDNameTreeNode) childNode1).getInternalDictionary());
        // Changed generic type from String to TestPDObject in cast
        assertEquals(childDict2, ((TestPDNameTreeNode) childNode2).getInternalDictionary());
        assertEquals(2, node.getDictionariesPassedToCreateChildNode().size());
        assertSame(childDict1, node.getDictionariesPassedToCreateChildNode().get(0));
        assertSame(childDict2, node.getDictionariesPassedToCreateChildNode().get(1));
    }
}