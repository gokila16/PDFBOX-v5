package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import java.io.IOException;

public class PDVisibleSigProperties_buildSignature_Test {

    @Test
    public void testBuildSignature() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        
        // Assuming we need to set a designer for the visibleSigProperties
        PDVisibleSignDesigner designer = new PDVisibleSignDesigner();
        designer.setPageWidth(200); // Set a sample page width
        designer.setPageHeight(100); // Set a sample page height
        visibleSigProperties.setPDVisibleSignDesigner(designer); // Set the designer

        // Act & Assert
        assertDoesNotThrow(() -> {
            visibleSigProperties.buildSignature();
        }, "The buildSignature method should not throw an IOException");
    }
}