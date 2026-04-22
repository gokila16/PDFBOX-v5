package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;

public class PDShading_create_Test {

    @Test
    void createThrowsIOExceptionForUnknownShadingType() throws Exception {
        // Setup:
        COSDictionary shadingDictionary = new COSDictionary();

        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> PDShading.create(shadingDictionary));

        // Assertions:
        Assertions.assertEquals("Error: Unknown shading type 0", thrown.getMessage());
    }
}