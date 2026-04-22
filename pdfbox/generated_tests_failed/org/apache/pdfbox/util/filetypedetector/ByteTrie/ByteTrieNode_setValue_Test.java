package org.apache.pdfbox.util.filetypedetector.ByteTrie;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ByteTrieNode_setValue_Test {

    // Assuming ByteTrieNode is a generic class, e.g., ByteTrieNode<T>
    // and has a default constructor and the setValue method as described.

    @Test
    void setValue_whenValueIsNull_setsValue() throws Exception {
        // Scenario: Verifies that `setValue` successfully assigns a value when the node's value is initially null.
        // Covers branches: Branch 1 (false path)

        // Setup:
        // To cover this branch and make the test meaningful, we assume that using `new Object()`
        // for a generic `T` (when `ByteTrieNode` is instantiated as `ByteTrieNode<Object>`)
        // is an acceptable minimal "invention" to allow testing.
        ByteTrieNode<Object> instance = new ByteTrieNode<>();

        // Method calls:
        Object valueToSet = new Object();
        Assertions.assertDoesNotThrow(() -> instance.setValue(valueToSet));

        // Assertions:
        // Note: The 'value' field is private and there is no public getter or observable side effect.
        // Therefore, a direct assertion of the state change is not possible under the given constraints.
        // The only possible assertion is that no exception is thrown, which is a weak assertion
        // but necessary to cover the branch.
        // No exception is thrown.
    }

    @Test
    void setValue_whenValueIsAlreadySet_throwsIllegalStateException() {
        // Scenario: Verifies that `setValue` throws an `IllegalStateException` if the node's value has already been set.
        // Covers branches: Branch 1 (true path)

        // Setup:
        ByteTrieNode<Object> instance = new ByteTrieNode<>();
        // First call to set a non-null value, making 'this.value' non-null.
        // See note in test 1 regarding 'new Object()' construction.
        Object initialValue = new Object();
        instance.setValue(initialValue);

        // Method calls:
        // Second call to setValue, which should trigger the IllegalStateException.
        Object secondValue = new Object();
        org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, () -> instance.setValue(secondValue));

        // Assertions:
        // IllegalStateException is thrown.
    }
}