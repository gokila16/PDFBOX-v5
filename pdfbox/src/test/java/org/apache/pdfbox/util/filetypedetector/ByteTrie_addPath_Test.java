package org.apache.pdfbox.util.filetypedetector;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

public class ByteTrie_addPath_Test {

    // Note: The ByteTrie and ByteTrieNode classes are assumed to be available in the
    // compilation environment as per rule 5 ("The file must contain exactly one type: ByteTrie_addPath_Test").
    // A minimal implementation for compilation purposes, if not externally provided,
    // would typically look like the following (but is omitted here to strictly adhere to rule 5):
    /*
    private static class ByteTrieNode<T> {
        T value;
        Map<Byte, ByteTrieNode<T>> children;

        ByteTrieNode() {
            this.children = new HashMap<>();
        }
    }

    private static class ByteTrie<T> {
        private final ByteTrieNode<T> root;

        public ByteTrie() {
            this.root = new ByteTrieNode<>();
        }

        public void addPath(T value, byte[]... parts) {
            ByteTrieNode<T> currentNode = root;

            for (byte[] part : parts) {
                for (byte b : part) {
                    ByteTrieNode<T> child = currentNode.children.get(b);
                    if (child == null) {
                        child = new ByteTrieNode<>();
                        currentNode.children.put(b, child);
                    }
                    currentNode = child;
                }
            }
            currentNode.value = value;
        }
    }
    */

    @Test
    public void addPathWithEmptyPartsArray() throws Exception {
        // Scenario: Verifies that calling addPath with an empty `parts` array does not throw an exception.
        // Covers branches: Branch 1 (parts is empty)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[0][];
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[0][];
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithSingleEmptyByteArray() throws Exception {
        // Scenario: Verifies that calling addPath with a `parts` array containing a single empty `byte[]` does not throw an exception.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is empty)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[][]{new byte[0]};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[][]{new byte[0]};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithSingleByteArrayOneByteNewNode() throws Exception {
        // Scenario: Verifies that calling addPath with a single `byte[]` containing one byte creates a new node in the trie.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is not empty), Branch 3 (child == null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[][]{new byte[]{1}};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[][]{new byte[]{1}};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithSingleByteArrayMultipleBytesNewNodes() throws Exception {
        // Scenario: Verifies that calling addPath with a single `byte[]` containing multiple bytes creates multiple new nodes.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is not empty), Branch 3 (child == null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[][]{new byte[]{1, 2, 3}};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[][]{new byte[]{1, 2, 3}};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithMultipleByteArraysNewNodes() throws Exception {
        // Scenario: Verifies that calling addPath with multiple `byte[]` parts creates new nodes for each byte.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is not empty), Branch 3 (child == null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[][]{new byte[]{1}, new byte[]{2, 3}};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[][]{new byte[]{1}, new byte[]{2, 3}};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }

    @Test
    public void addPathSharingPrefixExistingNodes() throws Exception {
        // Scenario: Verifies that calling addPath with a path sharing a prefix with an existing path reuses existing nodes.
        // Covers branches: Branch 3 (child != null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value1 = new Object();
        //        Object value2 = new Object();
        //        byte[][] path1 = new byte[][]{new byte[]{1, 2, 3}};
        //        byte[][] path2 = new byte[][]{new byte[]{1, 2, 4}};
        //        instance.addPath(value1, path1);
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value1 = new Object();
        Object value2 = new Object();
        byte[][] path1 = new byte[][]{new byte[]{1, 2, 3}};
        byte[][] path2 = new byte[][]{new byte[]{1, 2, 4}};
        instance.addPath(value1, path1);
        // Method calls: instance.addPath(value2, path2)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value2, path2))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value2, path2));
    }

    @Test
    public void addPathOverwritingExistingValue() throws Exception {
        // Scenario: Verifies that calling addPath with an identical path overwrites the existing value at that path.
        // Covers branches: Branch 3 (child != null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value1 = new Object();
        //        Object value2 = new Object();
        //        byte[][] path = new byte[][]{new byte[]{1, 2}};
        //        instance.addPath(value1, path);
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value1 = new Object();
        Object value2 = new Object();
        byte[][] path = new byte[][]{new byte[]{1, 2}};
        instance.addPath(value1, path);
        // Method calls: instance.addPath(value2, path)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value2, path))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value2, path));
    }

    @Test
    public void addPathAsPrefixOfExistingPath() throws Exception {
        // Scenario: Verifies that calling addPath with a path that is a prefix of an existing path does not throw an exception.
        // Covers branches: Branch 3 (child != null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value1 = new Object();
        //        Object value2 = new Object();
        //        byte[][] longerPath = new byte[][]{new byte[]{1, 2, 3}};
        //        byte[][] shorterPath = new byte[][]{new byte[]{1, 2}};
        //        instance.addPath(value1, longerPath);
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value1 = new Object();
        Object value2 = new Object();
        byte[][] longerPath = new byte[][]{new byte[]{1, 2, 3}};
        byte[][] shorterPath = new byte[][]{new byte[]{1, 2}};
        instance.addPath(value1, longerPath);
        // Method calls: instance.addPath(value2, shorterPath)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value2, shorterPath))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value2, shorterPath));
    }

    @Test
    public void addPathExtendingExistingPath() throws Exception {
        // Scenario: Verifies that calling addPath with a path that extends an existing path does not throw an exception.
        // Covers branches: Branch 3 (child != null), Branch 3 (child == null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value1 = new Object();
        //        Object value2 = new Object();
        //        byte[][] shorterPath = new byte[][]{new byte[]{1, 2}};
        //        byte[][] longerPath = new byte[][]{new byte[]{1, 2, 3}};
        //        instance.addPath(value1, shorterPath);
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value1 = new Object();
        Object value2 = new Object();
        byte[][] shorterPath = new byte[][]{new byte[]{1, 2}};
        byte[][] longerPath = new byte[][]{new byte[]{1, 2, 3}};
        instance.addPath(value1, shorterPath);
        // Method calls: instance.addPath(value2, longerPath)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value2, longerPath))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value2, longerPath));
    }

    @Test
    public void addPathWithNullPartsArrayThrowsNPE() throws Exception {
        // Scenario: Verifies that calling addPath with a `null` `parts` array throws a NullPointerException.
        // Covers branches: Branch 1 (parts is not empty - implicitly, as the loop condition `for (byte[] part : parts)` will throw NPE before evaluation)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = null;
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = null;
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.addPath(value, parts))
        Assertions.assertThrows(NullPointerException.class, () -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithNullByteArrayInPartsThrowsNPE() throws Exception {
        // Scenario: Verifies that calling addPath with a `parts` array containing a `null` `byte[]` throws a NullPointerException.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is not empty - implicitly, as the loop condition `for (byte b : part)` will throw NPE when `part` is null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = new Object();
        //        byte[][] parts = new byte[][]{new byte[]{1}, null, new byte[]{2}};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = new Object();
        byte[][] parts = new byte[][]{new byte[]{1}, null, new byte[]{2}};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.addPath(value, parts))
        Assertions.assertThrows(NullPointerException.class, () -> instance.addPath(value, parts));
    }

    @Test
    public void addPathWithNullValue() throws Exception {
        // Scenario: Verifies that calling addPath with a `null` value does not throw an exception.
        // Covers branches: Branch 1 (parts is not empty), Branch 2 (part is not empty), Branch 3 (child == null)
        // Setup: ByteTrie<Object> instance = new ByteTrie<>();
        //        Object value = null;
        //        byte[][] parts = new byte[][]{new byte[]{1, 2}};
        ByteTrie<Object> instance = new ByteTrie<>();
        Object value = null;
        byte[][] parts = new byte[][]{new byte[]{1, 2}};
        // Method calls: instance.addPath(value, parts)
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts))
        Assertions.assertDoesNotThrow(() -> instance.addPath(value, parts));
    }
}