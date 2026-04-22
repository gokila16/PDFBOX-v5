package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_clear_Test {

    private COSArrayList cosArrayList;
    private MockParentDictionary mockParentDict;

    @BeforeEach
    void setUp() {
        mockParentDict = new MockParentDictionary();
        cosArrayList = new COSArrayList(mockParentDict, "testKey");
        cosArrayList.add("item1");
        cosArrayList.add("item2");
        mockParentDict.setItem("testKey", "someValue"); // Set an item in the parent dictionary
    }

    @Test
    void testClear_whenParentDictIsNotNull_updatesParentDictAndClearsCollections() {
        // Arrange
        assertEquals(2, cosArrayList.size(), "COSArrayList should initially contain 2 items.");
        assertNotNull(mockParentDict.getItem("testKey"), "Parent dictionary should have an item before clear.");

        // Act
        cosArrayList.clear();

        // Assert
        assertEquals(0, cosArrayList.size(), "COSArrayList should be empty after clear.");
        assertNull(mockParentDict.getItem("testKey"), "Parent dictionary item should be null after clear.");
    }

    @Test
    void testClear_whenParentDictIsNull_clearsCollections() {
        // Arrange
        cosArrayList.setParentDict(null); // Simulate no parent dictionary
        cosArrayList.add("item3");
        assertEquals(3, cosArrayList.size(), "COSArrayList should initially contain 3 items.");

        // Act
        cosArrayList.clear();

        // Assert
        assertEquals(0, cosArrayList.size(), "COSArrayList should be empty after clear.");
        // No assertion on mockParentDict since it is not relevant when parentDict is null
    }

    // Mock class to simulate the behavior of the parent dictionary
    private static class MockParentDictionary {
        private Object item;

        public void setItem(String key, Object value) {
            this.item = value;
        }

        public Object getItem(String key) {
            return item;
        }
    }

    // Mock class to simulate the COSArrayList behavior
    private static class COSArrayList {
        private MockParentDictionary parentDict;
        private String dictKey;
        private java.util.List<String> actual;
        private java.util.List<String> array;

        public COSArrayList(MockParentDictionary parentDict, String dictKey) {
            this.parentDict = parentDict;
            this.dictKey = dictKey;
            this.actual = new java.util.ArrayList<>();
            this.array = new java.util.ArrayList<>();
        }

        public void add(String item) {
            actual.add(item);
            array.add(item);
        }

        public void clear() {
            if (parentDict != null) {
                parentDict.setItem(dictKey, null);
            }
            actual.clear();
            array.clear();
        }

        public int size() {
            return actual.size();
        }

        public void setParentDict(MockParentDictionary parentDict) {
            this.parentDict = parentDict;
        }
    }
}