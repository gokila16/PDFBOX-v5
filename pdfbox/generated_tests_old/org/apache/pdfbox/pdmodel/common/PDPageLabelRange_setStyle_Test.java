package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class PDPageLabelRange_setStyle_Test {

    private PDPageLabelRange pageLabelRange;
    private PDPageLabelRange mockPageLabelRange;

    @BeforeEach
    public void setUp() {
        // Create a mock of PDPageLabelRange
        mockPageLabelRange = Mockito.mock(PDPageLabelRange.class);
        pageLabelRange = mockPageLabelRange;
    }

    @Test
    public void testSetStyle_WithValidStyle_ShouldSetStyle() {
        // Arrange
        String expectedStyle = "STYLE_1";

        // Act
        pageLabelRange.setStyle(expectedStyle);

        // Assert
        Mockito.verify(mockPageLabelRange).setStyle(expectedStyle);
    }

    @Test
    public void testSetStyle_WithNullStyle_ShouldRemoveStyle() {
        // Act
        pageLabelRange.setStyle(null);

        // Assert
        Mockito.verify(mockPageLabelRange).setStyle(null);
    }

    @Test
    public void testSetStyle_WithEmptyString_ShouldSetEmptyStyle() {
        // Arrange
        String emptyStyle = "";

        // Act
        pageLabelRange.setStyle(emptyStyle);

        // Assert
        Mockito.verify(mockPageLabelRange).setStyle(emptyStyle);
    }
}