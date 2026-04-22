package org.apache.pdfbox.pdmodel.common.function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

// Create a concrete subclass of PDFunction for testing
class TestPDFunction extends PDFunction {
    @Override
    public COSArray getRangeValues() {
        return null; // Default implementation for testing
    }
}

public class PDFunction_getNumberOfOutputParameters_Test {

    @Mock
    private COSArray mockRangeValues;

    private TestPDFunction pdfFunction;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        pdfFunction = spy(new TestPDFunction());
    }

    @Test
    public void testGetNumberOfOutputParameters_WhenRangeValuesIsNull_ShouldReturnZero() {
        // Arrange
        when(pdfFunction.getRangeValues()).thenReturn(null);
        // Act
        int outputParametersCount = pdfFunction.getNumberOfOutputParameters();
        // Assert
        assertEquals(0, outputParametersCount, "Expected number of output parameters to be zero when range values are null.");
    }

    @Test
    public void testGetNumberOfOutputParameters_WhenRangeValuesHasValues_ShouldReturnCorrectCount() {
        // Arrange
        when(mockRangeValues.size()).thenReturn(4); // Example: 4 values means 2 output parameters
        when(pdfFunction.getRangeValues()).thenReturn(mockRangeValues);
        // Act
        int outputParametersCount = pdfFunction.getNumberOfOutputParameters();
        // Assert
        assertEquals(2, outputParametersCount, "Expected number of output parameters to be 2 when range values contain 4 elements.");
    }

    @Test
    public void testGetNumberOfOutputParameters_WhenCalledMultipleTimes_ShouldReturnCachedValue() {
        // Arrange
        when(mockRangeValues.size()).thenReturn(6); // Example: 6 values means 3 output parameters
        when(pdfFunction.getRangeValues()).thenReturn(mockRangeValues);
        // Act
        int firstCallCount = pdfFunction.getNumberOfOutputParameters();
        int secondCallCount = pdfFunction.getNumberOfOutputParameters();
        // Assert
        assertEquals(3, firstCallCount, "Expected number of output parameters to be 3 on first call.");
        assertEquals(3, secondCallCount, "Expected number of output parameters to be 3 on second call (should be cached).");
        verify(pdfFunction, times(1)).getRangeValues(); // Ensure getRangeValues is called only once
    }
}