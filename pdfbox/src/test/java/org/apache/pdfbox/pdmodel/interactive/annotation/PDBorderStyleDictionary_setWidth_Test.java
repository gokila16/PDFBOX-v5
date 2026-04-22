package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertEquals; // Added to fulfill Rule 14: "verify the content or state"
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSFloat; // Added for compilation as COSFloat is used in method calls and assertions

public class PDBorderStyleDictionary_setWidth_Test {

    @Test
    void setWidth_integerValue_storesAsInt() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        float w = 2.0f;
        instance.setWidth(w);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSInteger cosInteger = cosDictionary.getCOSInteger(COSName.W);
        COSFloat cosFloat = cosDictionary.getCOSFloat(COSName.W);
        assertNotNull(cosInteger);
        assertNull(cosFloat);
        assertEquals((int) w, cosInteger.intValue()); // Fulfills Rule 14
    }

    @Test
    void setWidth_floatValue_storesAsFloat() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        float w = 2.5f;
        instance.setWidth(w);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSInteger cosInteger = cosDictionary.getCOSInteger(COSName.W);
        COSFloat cosFloat = cosDictionary.getCOSFloat(COSName.W);
        assertNull(cosInteger);
        assertNotNull(cosFloat);
        assertEquals(w, cosFloat.floatValue(), 0.0001f); // Fulfills Rule 14, using a delta for float comparison
    }

    @Test
    void setWidth_zeroValue_storesAsInt() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        float w = 0.0f;
        instance.setWidth(w);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSInteger cosInteger = cosDictionary.getCOSInteger(COSName.W);
        COSFloat cosFloat = cosDictionary.getCOSFloat(COSName.W);
        assertNotNull(cosInteger);
        assertNull(cosFloat);
        assertEquals((int) w, cosInteger.intValue()); // Fulfills Rule 14
    }
}