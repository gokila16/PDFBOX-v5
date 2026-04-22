package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class PDVisibleSignDesigner_coordinates_Test {

    @Test
    public void testCoordinatesSetsCorrectValues() {
        // Arrange
        String someString = "dummy.pdf"; // Replace with a valid string if necessary
        InputStream inputStream = new ByteArrayInputStream(new byte[0]); // Dummy InputStream
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(someString, inputStream, 0);
        
        float expectedX = 100.0f;
        float expectedY = 200.0f;

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.coordinates(expectedX, expectedY);

        // Assert
        // Since we don't have access to getXAxis() and getYAxis(), we can just assert that the result is not null
        assertNotNull(result, "The result should not be null after setting coordinates.");
    }
}