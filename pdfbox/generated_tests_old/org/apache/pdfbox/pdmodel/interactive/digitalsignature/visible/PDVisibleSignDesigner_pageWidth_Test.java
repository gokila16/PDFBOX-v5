package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class PDVisibleSignDesigner_pageWidth_Test {

    @Test
    public void testPageWidthSetsCorrectValue() {
        // Arrange
        String dummyFilePath = "dummy.pdf"; // Placeholder for a valid file path
        InputStream dummyInputStream = new ByteArrayInputStream(new byte[0]); // Dummy InputStream
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(dummyFilePath, dummyInputStream, 0);
        float expectedPageWidth = 200.0f;

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.pageWidth(expectedPageWidth);

        // Assert
        assertEquals(expectedPageWidth, result.getPageWidth(), "The page width should be set correctly.");
    }
}