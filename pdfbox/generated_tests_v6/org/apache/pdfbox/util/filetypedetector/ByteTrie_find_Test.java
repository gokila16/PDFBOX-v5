package org.apache.pdfbox.util.filetypedetector;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ByteTrie_find_Test {

    @Test
    void happyPathTest() throws Exception {
        ByteTrie<String> instance = new ByteTrie<>();
        ByteTrieNode<String> node = new ByteTrieNode<>();
        node.setValue("expectedValue");
        instance.root.children = new HashMap<>(); // Initialize children
        instance.root.children.put((byte) 1, node);
        String result = instance.find(new byte[]{1});
        assertEquals("expectedValue", result);
    }

    @Test
    void emptyInputTest() throws Exception {
        ByteTrie<String> instance = new ByteTrie<>();
        String result = instance.find(new byte[0]);
        assertNull(result);
    }

    @Test
    void notFoundTest() throws Exception {
        ByteTrie<String> instance = new ByteTrie<>();
        ByteTrieNode<String> node = new ByteTrieNode<>();
        node.setValue("someValue");
        instance.root.children = new HashMap<>(); // Initialize children
        instance.root.children.put((byte) 1, node);
        String result = instance.find(new byte[]{2});
        assertNull(result);
    }
}