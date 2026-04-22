package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFField_setFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        fdfField = new FDFField();
    }

    @Test
    void testSetFieldFlags_NonNullValue() {
        // Given
        Integer fieldFlags = 5; // Example field flags value

        // When
        fdfField.setFieldFlags(fieldFlags);

        // Then
        // Compare the COSInteger representation of the fieldFlags
        assertEquals(COSInteger.get(fieldFlags), fdfField.getFieldFlags(), "The field flags should be set correctly.");
    }

    @Test
    void testSetFieldFlags_NullValue() {
        // Given
        Integer fieldFlags = null;

        // When
        fdfField.setFieldFlags(fieldFlags);

        // Then
        // Check that the field flags are null
        assertEquals(null, fdfField.getFieldFlags(), "The field flags should be null when set to null.");
    }
}