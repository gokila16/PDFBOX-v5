package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.apache.pdfbox.cos.COSDictionary; // Assuming this is the correct import

public class FDFIconFit_getScaleType_Test {

    private static final String SCALE_TYPE_PROPORTIONAL = "Proportional";
    private static final String CUSTOM_SCALE_TYPE = "CustomScale";

    @Mock
    private COSDictionary cosDictionary; // Mocking COSDictionary instead of Fit

    private FDFIconFit fdfIconFit;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        fdfIconFit = new FDFIconFit(cosDictionary); // Assuming FDFIconFit takes COSDictionary
    }

    @Test
    public void testGetScaleType_ReturnsCustomScaleType_WhenFitReturnsCustomValue() {
        // Arrange
        when(cosDictionary.getString(COSName.S)).thenReturn(CUSTOM_SCALE_TYPE); // Assuming getString is the correct method

        // Act
        String scaleType = fdfIconFit.getScaleType();

        // Assert
        assertEquals(CUSTOM_SCALE_TYPE, scaleType, "Expected scale type to be the custom scale type.");
    }

    @Test
    public void testGetScaleType_ReturnsDefaultScaleType_WhenFitReturnsNull() {
        // Arrange
        when(cosDictionary.getString(COSName.S)).thenReturn(null); // Assuming getString is the correct method

        // Act
        String scaleType = fdfIconFit.getScaleType();

        // Assert
        assertEquals(SCALE_TYPE_PROPORTIONAL, scaleType, "Expected scale type to be the default proportional scale type.");
    }
}