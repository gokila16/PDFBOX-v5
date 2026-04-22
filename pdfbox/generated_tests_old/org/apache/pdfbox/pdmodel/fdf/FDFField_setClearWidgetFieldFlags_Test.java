package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFField_setClearWidgetFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        fdfField = new FDFField();
    }

    @Test
    void testSetClearWidgetFieldFlags_NonNullValue() {
        // Arrange
        Integer clearFieldFlag = 5; // Example flag value
        COSInteger expectedCOSInteger = COSInteger.get(clearFieldFlag);
        
        // Act
        fdfField.setClearWidgetFieldFlags(clearFieldFlag);
        
        // Assert
        // Since we cannot use getItem, we will check if the internal state is as expected
        // Assuming FDFField has a method to retrieve the clear widget field flags
        assertEquals(expectedCOSInteger.intValue(), fdfField.getClearWidgetFieldFlags(),
                     "The clear widget field flags should match the expected value.");
    }

    @Test
    void testSetClearWidgetFieldFlags_NullValue() {
        // Act
        fdfField.setClearWidgetFieldFlags(null);
        
        // Assert
        // Assuming FDFField has a method to retrieve the clear widget field flags
        assertNull(fdfField.getClearWidgetFieldFlags(), 
                     "The clear widget field flags should be null when the input flag is null.");
    }
}