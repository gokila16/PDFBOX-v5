package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

public class PDOutlineItemIterator_next_Test {

    @Test
    void nextReturnsFirstItemWhenAvailable() throws Exception {
        // Setup:
        // Assuming PDOutlineItem has a default constructor, as it's used in the original test
        // and no other constructor is provided in ALLOWED DEPENDENCY SIGNATURES.
        PDOutlineItem item1 = new PDOutlineItem();
        PDOutlineItemIterator iterator = new PDOutlineItemIterator(item1);

        // Method calls:
        PDOutlineItem actualItem = iterator.next();

        // Assertions:
        Assertions.assertSame(item1, actualItem);
    }
}