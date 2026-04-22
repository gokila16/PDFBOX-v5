package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDDeviceN_setAttributes_Test {

    private PDDeviceN pdDeviceN;
    private PDDeviceNAttributes validAttributes;

    @BeforeEach
    void setUp() {
        pdDeviceN = new PDDeviceN();
        validAttributes = new PDDeviceNAttributes(new COSDictionary());
    }

    @Test
    void testSetAttributes_WithValidAttributes() {
        // Arrange
        validAttributes.getCOSDictionary().setItem("Key", COSNull.NULL);

        // Act
        pdDeviceN.setAttributes(validAttributes);

        // Assert
        // Check if the attributes are set correctly
        assertEquals(validAttributes.getCOSDictionary(), pdDeviceN.getAttributes().getCOSDictionary(), 
                     "The attributes should be set correctly.");
    }

    @Test
    void testSetAttributes_WithNullAttributes() {
        // Act
        pdDeviceN.setAttributes(null);

        // Assert
        // Check if the attributes are null after setting to null
        assertNull(pdDeviceN.getAttributes(), 
                   "The attributes should be null after setting to null.");
    }
}