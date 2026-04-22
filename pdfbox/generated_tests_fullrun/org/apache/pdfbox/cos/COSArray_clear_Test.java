package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class COSArray_clear_Test
{
    @Test
    void clearEmptyArray() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();

        // Method calls:
        cosArray.clear();

        // Assertions:
        assertEquals(0, cosArray.size());
        assertTrue(cosArray.size() == 0);
    }
}