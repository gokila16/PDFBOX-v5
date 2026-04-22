package org.apache.pdfbox.text;

import java.util.Comparator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextPositionComparator_compare_Test {

    @Test
    void compareSameDirection() throws Exception {
        TextPositionComparator instance = new TextPositionComparator();
        TextPosition pos1 = new TextPosition(0, 0.0f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition pos2 = new TextPosition(0, 0.0f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        int result = instance.compare(pos1, pos2);
        assertEquals(0, result);
    }

    @Test
    void compareDifferentDirections() throws Exception {
        TextPositionComparator instance = new TextPositionComparator();
        TextPosition pos1 = new TextPosition(0, 0.0f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition pos2 = new TextPosition(0, 1.0f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        int result = instance.compare(pos1, pos2);
        assertTrue(result < 0);
    }

    @Test
    void compareWithTolerance() throws Exception {
        TextPositionComparator instance = new TextPositionComparator();
        TextPosition pos1 = new TextPosition(0, 0.0f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition pos2 = new TextPosition(0, 0.05f, 0.0f, (Matrix) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        int result = instance.compare(pos1, pos2);
        assertEquals(0, result);
    }
}