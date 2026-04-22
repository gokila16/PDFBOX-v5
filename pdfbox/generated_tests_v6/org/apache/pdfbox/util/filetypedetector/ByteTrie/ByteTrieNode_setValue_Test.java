package org.apache.pdfbox.util.filetypedetector.ByteTrie;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ByteTrieNode_setValue_Test {

    @Test
    void happyPathSetValue() throws Exception {
        ByteTrieNode instance = new ByteTrieNode();
        Object value = new Object(); // Replace with appropriate value type if necessary
        Assertions.assertDoesNotThrow(() -> instance.setValue(value));
    }

    @Test
    void edgeCaseSetValueAlreadySet() throws Exception {
        ByteTrieNode instance = new ByteTrieNode();
        Object value = new Object(); // Replace with appropriate value type if necessary
        instance.setValue(value);
        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> instance.setValue(value));
        Assertions.assertEquals("Value already set for this trie node", exception.getMessage());
    }

    @Test
    void nullValueSet() throws Exception {
        ByteTrieNode instance = new ByteTrieNode();
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> instance.setValue((Object) null));
        Assertions.assertNotNull(exception);
    }
}