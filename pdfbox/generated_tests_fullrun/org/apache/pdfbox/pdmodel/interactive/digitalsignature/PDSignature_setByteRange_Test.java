package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.lang.IndexOutOfBoundsException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

public class PDSignature_setByteRange_Test {

    @Test
    void setByteRange_invalidLengthRange_noChangeToDictionary() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSignature signature = new PDSignature(dictionary);
        int[] range = {1, 2, 3}; // Length 3, not 4

        // Method calls:
        signature.setByteRange(range);

        // Assertions:
        assertFalse(dictionary.containsKey(COSName.BYTERANGE));
        assertNull(dictionary.getItem(COSName.BYTERANGE));
    }

    @Test
    void setByteRange_validLengthRange_setsByteRangeInDictionary() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSignature signature = new PDSignature(dictionary);
        int[] range = {0, 100, 200, 300};

        // Method calls:
        signature.setByteRange(range);

        // Assertions:
        COSBase byteRangeItem = dictionary.getItem(COSName.BYTERANGE);
        assertNotNull(byteRangeItem);
        assertTrue(byteRangeItem instanceof COSArray);
        COSArray cosArray = (COSArray) byteRangeItem;
        assertNotNull(cosArray.getObject(0));
        assertTrue(cosArray.getObject(0) instanceof COSInteger);
        assertEquals(0, ((COSInteger) cosArray.getObject(0)).intValue());
        assertNotNull(cosArray.getObject(1));
        assertTrue(cosArray.getObject(1) instanceof COSInteger);
        assertEquals(100, ((COSInteger) cosArray.getObject(1)).intValue());
        assertNotNull(cosArray.getObject(2));
        assertTrue(cosArray.getObject(2) instanceof COSInteger);
        assertEquals(200, ((COSInteger) cosArray.getObject(2)).intValue());
        assertNotNull(cosArray.getObject(3));
        assertTrue(cosArray.getObject(3) instanceof COSInteger);
        assertEquals(300, ((COSInteger) cosArray.getObject(3)).intValue());
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(4)); // Verifies array size is exactly 4
    }
}