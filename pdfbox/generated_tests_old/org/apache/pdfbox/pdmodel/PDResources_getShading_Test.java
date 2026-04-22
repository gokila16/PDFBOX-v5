package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDResources_getShading_Test {

    private PDResources pdResources;
    private COSName shadingName;

    @BeforeEach
    void setUp() {
        pdResources = new PDResources();
        shadingName = COSName.getPDFName("shading1");
    }

    @Test
    void testGetShading_ReturnsNull_WhenNoShadingExists() throws IOException {
        // Act
        PDShading result = pdResources.getShading(shadingName);

        // Assert
        assertNull(result, "Expected to return null when no shading resource exists.");
    }
}