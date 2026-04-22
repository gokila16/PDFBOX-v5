package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

// Assuming Fit is an interface or class that has the method getNameAsString
interface Fit {
    String getNameAsString(String name);
}

// Assuming COSName is a class that contains constant values
class COSName {
    public static final String SW = "SW"; // Placeholder for the actual COSName value
}

// Assuming FDFIconFit is a class that has a constructor accepting Fit and a method getScaleOption
class FDFIconFit {
    private Fit fit;

    public FDFIconFit(Fit fit) {
        this.fit = fit;
    }

    public String getScaleOption() {
        String fitName = fit.getNameAsString(COSName.SW);
        return fitName != null ? fitName : "Always"; // Assuming "Always" is the default return value
    }
}

public class FDFIconFit_getScaleOption_Test {

    private static final String SCALE_OPTION_ALWAYS = "Always";
    private static final String SCALE_OPTION_FIT = "Fit";

    @Mock
    private Fit fit; // Mocking the Fit interface

    private FDFIconFit fdfIconFit; // Instance of FDFIconFit

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        fdfIconFit = new FDFIconFit(fit); // Initialize with the mocked fit
    }

    @Test
    public void testGetScaleOption_ReturnsAlways_WhenFitNameIsNull() {
        // Arrange
        when(fit.getNameAsString(COSName.SW)).thenReturn(null);

        // Act
        String scaleOption = fdfIconFit.getScaleOption();

        // Assert
        assertEquals(SCALE_OPTION_ALWAYS, scaleOption, "Expected scale option to be 'Always' when fit name is null.");
    }

    @Test
    public void testGetScaleOption_ReturnsFitName_WhenFitNameIsNotNull() {
        // Arrange
        when(fit.getNameAsString(COSName.SW)).thenReturn(SCALE_OPTION_FIT);

        // Act
        String scaleOption = fdfIconFit.getScaleOption();

        // Assert
        assertEquals(SCALE_OPTION_FIT, scaleOption, "Expected scale option to match the fit name when it is not null.");
    }
}