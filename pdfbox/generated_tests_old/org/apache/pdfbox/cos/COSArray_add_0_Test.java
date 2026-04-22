package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class COSArray_add_0_Test {

    private COSArray cosArray;

    @BeforeEach
    public void setUp() {
        cosArray = new COSArray();
    }

    @Test
    public void testAddDirectCOSBaseObject() {
        COSBase directObject = new COSBase(true, null);
        cosArray.add(directObject);

        assertEquals(1, cosArray.getObjects().size());
        assertTrue(cosArray.getObjects().contains(directObject));
    }

    @Test
    public void testAddIndirectCOSDictionary() {
        COSDictionary indirectDictionary = new COSDictionary(false, 1);
        cosArray.add(indirectDictionary);

        assertEquals(1, cosArray.getObjects().size());
        assertTrue(cosArray.getObjects().get(0) instanceof COSObject);
    }

    @Test
    public void testAddIndirectCOSArray() {
        COSArray indirectArray = new COSArray();
        indirectArray.add(new COSBase(false, 2));
        cosArray.add(indirectArray);

        assertEquals(1, cosArray.getObjects().size());
        assertTrue(cosArray.getObjects().get(0) instanceof COSObject);
    }
}