package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class PDVisibleSignDesigner_formatterRectangleParameters_Test {

    @Test
    public void testFormatterRectangleParameters() throws IOException {
        // Arrange
        String placeholderString = "placeholder"; // Placeholder for the required String parameter
        ByteArrayInputStream inputStream = new ByteArrayInputStream(new byte[0]); // Placeholder for InputStream
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(placeholderString, inputStream, 0);
        int[] expectedRectangleParameters = {100, 200, 300, 400};

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.formatterRectangleParameters(expectedRectangleParameters);

        // Assert
        assertArrayEquals(expectedRectangleParameters, result.getFormatterRectangleParameters(), 
                          "The formatter rectangle parameters should match the expected values.");
    }
}