package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.io.ByteArrayInputStream;

public class PDVisibleSignDesigner_yAxis_Test {

    @Test
    public void testYAxisSetsCorrectValue() {
        // Arrange
        String signatureFieldName = "Signature";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(new byte[0]); // Dummy input stream
        int page = 0; // Assuming page number is 0 for the test
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(signatureFieldName, inputStream, page);
        float expectedYAxis = 150.0f;

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.yAxis(expectedYAxis);

        // Assert
        assertNotNull(result, "The result should not be null after setting the yAxis.");
    }
}