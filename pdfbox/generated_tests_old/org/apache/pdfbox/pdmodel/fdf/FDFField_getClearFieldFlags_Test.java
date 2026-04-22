package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FDFField_getClearFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    public void setUp() {
        // Create a real instance of FDFField instead of mocking
        fdfField = new FDFField();
    }

    @Test
    public void testGetClearFieldFlags_WhenClrFfIsPresent_ShouldReturnCorrectValue() {
        // Arrange
        COSNumber expectedClearFieldFlag = new COSNumber(5);
        fdfField.setDictionaryObject(COSName.CLR_FF, expectedClearFieldFlag); // Assuming this method exists

        // Act
        Integer actualClearFieldFlag = fdfField.getClearFieldFlags();

        // Assert
        assertEquals(expectedClearFieldFlag.intValue(), actualClearFieldFlag);
    }

    @Test
    public void testGetClearFieldFlags_WhenClrFfIsNotPresent_ShouldReturnNull() {
        // Arrange
        fdfField.setDictionaryObject(COSName.CLR_FF, null); // Assuming this method exists

        // Act
        Integer actualClearFieldFlag = fdfField.getClearFieldFlags();

        // Assert
        assertNull(actualClearFieldFlag);
    }
}