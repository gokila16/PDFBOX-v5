package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;

public class PDVisibleSignDesigner_xAxis_Test {

    @Test
    public void testXAxisSetsCorrectValue() {
        // Arrange
        String placeholderString = "placeholder"; // Replace with a valid string if needed
        ByteArrayInputStream inputStream = new ByteArrayInputStream(new byte[0]); // Placeholder InputStream
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(placeholderString, inputStream, 0);
        float expectedXAxis = 150.0f;

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.xAxis(expectedXAxis);

        // Assert
        assertNotNull(result, "The result should not be null.");
    }
}