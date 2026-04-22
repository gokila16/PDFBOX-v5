package org.apache.pdfbox.text;

import org.apache.pdfbox.text.TextPosition;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TextPositionComparator_compare_Test {

    @Test
    public void testCompare() {
        // Create two TextPosition objects with the same parameters
        TextPosition pos1 = new TextPosition(0, 0, 0, null, 0, 0, 0, 0, 0, "", new int[0], null, 0, 0);
        TextPosition pos2 = new TextPosition(0, 0, 0, null, 0, 0, 0, 0, 0, "", new int[0], null, 0, 0);
        
        // Create an instance of the comparator
        TextPositionComparator comparator = new TextPositionComparator();
        
        // Compare the two TextPosition objects
        int result = comparator.compare(pos1, pos2);
        
        // Assert that the result is 0 (indicating they are equal)
        assertEquals(0, result);
    }
}