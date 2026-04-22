package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDBorderStyleDictionary_setWidth_Test {

    private PDBorderStyleDictionary borderStyleDictionary;

    @BeforeEach
    void setUp() {
        // Initialize the PDBorderStyleDictionary with a mock or real COS object
        borderStyleDictionary = new PDBorderStyleDictionary();
    }

    @Test
    void testSetWidthWithIntegerValue() {
        // Given an integer width
        float width = 2.0f;

        // When setting the width
        borderStyleDictionary.setWidth(width);

        // Then the COS object should store it as an integer
        assertEquals(2, borderStyleDictionary.getCOSObject().getInt(COSName.W));
    }

    @Test
    void testSetWidthWithFloatValue() {
        // Given a float width that is not an integer
        float width = 2.5f;

        // When setting the width
        borderStyleDictionary.setWidth(width);

        // Then the COS object should store it as a float
        assertEquals(2.5f, borderStyleDictionary.getCOSObject().getFloat(COSName.W), 0.001f);
    }

    @Test
    void testSetWidthWithZero() {
        // Given a width of zero
        float width = 0.0f;

        // When setting the width
        borderStyleDictionary.setWidth(width);

        // Then the COS object should store it as an integer (0)
        assertEquals(0, borderStyleDictionary.getCOSObject().getInt(COSName.W));
    }
}