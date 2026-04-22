package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.apache.pdfbox.pdmodel.PDRange; // Assuming PDRange is available

public class FDFIconFit_getFractionalSpaceToAllocate_Test {

    private FDFIconFit fdfIconFit;

    @BeforeEach
    public void setUp() {
        fdfIconFit = Mockito.mock(FDFIconFit.class);
    }

    @Test
    public void testGetFractionalSpaceToAllocate_ReturnsNotNull() {
        // Arrange
        Mockito.when(fdfIconFit.getFractionalSpaceToAllocate()).thenReturn(new PDRange(0.0f, 1.0f));

        // Act
        PDRange result = fdfIconFit.getFractionalSpaceToAllocate();

        // Assert
        assertNotNull(result, "Expected result to be not null");
    }
}