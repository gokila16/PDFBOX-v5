package org.apache.pdfbox.util.filetypedetector;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Objects;

public class ByteTrie_addPath_Test {

    // Assuming ByteTrie class exists in the same package or is otherwise accessible,
    // and has the following public methods for testing purposes, as per the test plan:
    // public T find(byte[] bytes) // Replaces getValue(byte[]... parts) and getValue()
    // public int getMaxDepth()

    @Test
    void addPathWithEmptyPartsArray() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        instance.addPath((Integer) 100);
        assertEquals(Integer.valueOf(100), instance.find(new byte[0]));
        assertEquals(0, instance.getMaxDepth());
    }

    @Test
    void addPathWithSingleBytePart() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] part1 = new byte[]{1};
        instance.addPath((Integer) 1, part1);
        assertEquals(Integer.valueOf(1), instance.find(new byte[]{1}));
        assertEquals(1, instance.getMaxDepth());
    }

    @Test
    void addPathWithEmptyBytePart() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] emptyPart = new byte[0];
        byte[] part2 = new byte[]{2};
        instance.addPath((Integer) 2, emptyPart, part2);
        assertEquals(Integer.valueOf(2), instance.find(new byte[]{2}));
        assertEquals(1, instance.getMaxDepth());
    }

    @Test
    void addPathWithMultipleBytePartsCreatingNewNodes() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] part1 = new byte[]{1};
        byte[] part2 = new byte[]{2};
        instance.addPath((Integer) 12, part1, part2);
        assertEquals(Integer.valueOf(12), instance.find(new byte[]{1, 2}));
        assertEquals(2, instance.getMaxDepth());
    }

    @Test
    void addPathOverlappingExistingPrefix() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] path1_part1 = new byte[]{1};
        byte[] path1_part2 = new byte[]{2};
        byte[] path2_part2 = new byte[]{3};
        instance.addPath((Integer) 12, path1_part1, path1_part2);
        instance.addPath((Integer) 13, path1_part1, path2_part2);
        assertEquals(Integer.valueOf(12), instance.find(new byte[]{1, 2}));
        assertEquals(Integer.valueOf(13), instance.find(new byte[]{1, 3}));
        assertEquals(2, instance.getMaxDepth());
    }

    @Test
    void addPathOverwritingExistingPathValue() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] path = new byte[]{1, 2};
        instance.addPath((Integer) 12, path);
        // The original code had '12_new' which is an illegal numeric literal.
        // Changed to a valid integer literal '13' to fix the compilation error.
        instance.addPath((Integer) 13, path);
        assertEquals(Integer.valueOf(13), instance.find(new byte[]{1, 2}));
        assertEquals(2, instance.getMaxDepth());
    }

    @Test
    void addPathExtendingExistingPath() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] prefix = new byte[]{1, 2};
        byte[] extension = new byte[]{3};
        instance.addPath((Integer) 12, prefix);
        instance.addPath((Integer) 123, prefix, extension);
        assertEquals(Integer.valueOf(12), instance.find(new byte[]{1, 2}));
        assertEquals(Integer.valueOf(123), instance.find(new byte[]{1, 2, 3}));
        assertEquals(3, instance.getMaxDepth());
    }

    @Test
    void addPathWithShorterPathAfterLongerPath() throws Exception {
        ByteTrie<Integer> instance = new ByteTrie<>();
        byte[] longPath = new byte[]{1, 2, 3};
        byte[] shortPath = new byte[]{1, 2};
        instance.addPath((Integer) 123, longPath);
        instance.addPath((Integer) 12, shortPath);
        assertEquals(Integer.valueOf(123), instance.find(new byte[]{1, 2, 3}));
        assertEquals(Integer.valueOf(12), instance.find(new byte[]{1, 2}));
        assertEquals(3, instance.getMaxDepth());
    }
}