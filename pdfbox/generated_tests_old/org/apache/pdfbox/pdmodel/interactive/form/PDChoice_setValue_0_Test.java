package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDChoice_setValue_0_Test {

    private PDChoice pdChoice;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary to simulate the behavior of the COS object
        mockCOSDictionary = mock(COSDictionary.class);
        pdChoice = new PDChoice(mockCOSDictionary); // Assuming PDChoice is the correct class
    }

    @Test
    void testSetValue_ValidValue_SetsValueCorrectly() throws IOException {
        // Arrange
        String expectedValue = "Option1";

        // Act
        pdChoice.setValue(expectedValue);

        // Assert
        verify(mockCOSDictionary).setString(COSName.V, expectedValue);
        assertEquals(expectedValue, mockCOSDictionary.getString(COSName.V));
    }

    @Test
    void testSetValue_NullValue_SetsValueToNull() throws IOException {
        // Arrange
        String expectedValue = null;

        // Act
        pdChoice.setValue(expectedValue);

        // Assert
        verify(mockCOSDictionary).setString(COSName.V, expectedValue);
        assertEquals(expectedValue, mockCOSDictionary.getString(COSName.V));
    }

    @Test
    void testSetValue_EmptyValue_SetsValueToEmptyString() throws IOException {
        // Arrange
        String expectedValue = "";

        // Act
        pdChoice.setValue(expectedValue);

        // Assert
        verify(mockCOSDictionary).setString(COSName.V, expectedValue);
        assertEquals(expectedValue, mockCOSDictionary.getString(COSName.V));
    }
}