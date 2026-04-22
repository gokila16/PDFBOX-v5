package org.apache.pdfbox.util.filetypedetector;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ByteTrie_addPath_Test {

    @Test
    void addPath_happyPath() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        Integer value = 1; // TODO: parameter could not be resolved
        byte[] parts = new byte[]{(byte)0xff, (byte)0xd8};
        instance.addPath(value, parts);
        ByteTrieNode<Integer> childNode1 = instance.root.children.get((byte)0xff);
        ByteTrieNode<Integer> childNode2 = childNode1.children.get((byte)0xd8);
        assertEquals(value, childNode2.value); // Accessing value directly since no getter is available
    }

    @Test
    void addPath_edgeCase_emptyParts() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        Integer value = 2; // TODO: parameter could not be resolved
        byte[] parts = new byte[0];
        instance.addPath(value, parts);
        assertEquals(value, instance.root.value); // Accessing value directly since no getter is available
    }

    @Test
    void addPath_expectedException_nullValue() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] parts = new byte[]{(byte)0xff, (byte)0xd8};
        assertThrows(NullPointerException.class, () -> instance.addPath((Integer) null, parts));
    }
}