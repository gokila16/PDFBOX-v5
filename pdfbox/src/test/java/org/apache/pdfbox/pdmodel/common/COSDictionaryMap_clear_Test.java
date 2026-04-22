package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import java.util.Map; // Added for casting null in constructor as per plan's implicit requirement

public class COSDictionaryMap_clear_Test {

    @Test
    void clearEmptyMap() throws Exception {
        // Setup:
        COSDictionaryMap instance = new COSDictionaryMap((Map<COSName, COSBase>)null, (COSDictionary)null);

        // Method calls:
        instance.clear();

        // Assertions:
        assertEquals(0, instance.size());
        assertTrue(instance.isEmpty());
    }

    @Test
    void clearNonEmptyMap() throws Exception {
        // Setup:
        COSDictionaryMap instance = new COSDictionaryMap((Map<COSName, COSBase>)null, (COSDictionary)null);
        COSName key1 = new COSName("Key1");
        COSString value1 = new COSString("Value1");
        instance.put(key1, value1);
        COSName key2 = new COSName("Key2");
        COSString value2 = new COSString("Value2");
        instance.put(key2, value2);

        // Method calls:
        instance.clear();

        // Assertions:
        assertEquals(0, instance.size());
        assertTrue(instance.isEmpty());
    }
}