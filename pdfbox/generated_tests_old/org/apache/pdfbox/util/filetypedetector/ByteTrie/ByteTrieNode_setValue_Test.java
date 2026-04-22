package org.apache.pdfbox.util.filetypedetector.ByteTrie;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Mock implementation of ByteTrieNode for testing purposes
class ByteTrieNode<T> {
    private T value;
    private boolean isValueSet = false;

    public void setValue(T value) {
        if (isValueSet) {
            throw new IllegalStateException("Value already set for this trie node");
        }
        this.value = value;
        isValueSet = true;
    }

    public T getValue() {
        return value;
    }
}

class ByteTrieNode_setValue_Test {

    @Test
    void testSetValueSuccessfully() {
        // Arrange
        ByteTrieNode<String> byteTrieNode = new ByteTrieNode<>();
        String expectedValue = "testValue";

        // Act
        byteTrieNode.setValue(expectedValue);

        // Assert
        assertEquals(expectedValue, byteTrieNode.getValue(), "The value should be set correctly.");
    }

    @Test
    void testSetValueThrowsExceptionWhenValueAlreadySet() {
        // Arrange
        ByteTrieNode<String> byteTrieNode = new ByteTrieNode<>();
        String firstValue = "firstValue";
        String secondValue = "secondValue";
        byteTrieNode.setValue(firstValue);

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            byteTrieNode.setValue(secondValue);
        });

        assertEquals("Value already set for this trie node", exception.getMessage(), "Exception message should match.");
    }
}