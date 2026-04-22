package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDSeparation;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDDeviceNAttributes_getColorants_Test {

    @Test
    public void testGetColorants_WithExistingColorants() throws IOException {
        // Arrange
        PDResources resources = new PDResources();
        COSArray colorantsArray = new COSArray();
        COSName colorantName = COSName.getPDFName("Cyan");
        
        // Create a valid PDSeparation instance
        COSArray separationArray = new COSArray();
        separationArray.add(COSName.getPDFName("DeviceRGB")); // Example color space
        PDSeparation separation = new PDSeparation(separationArray);
        
        // Add the PDSeparation to the colorants array
        colorantsArray.add(colorantName);
        colorantsArray.add(separation.getCOSObject());
        
        PDDeviceNAttributes deviceNAttributes = new PDDeviceNAttributes();
        deviceNAttributes.getCOSDictionary().setItem(COSName.COLORANTS, colorantsArray);

        // Act
        Map<String, PDSeparation> colorants = deviceNAttributes.getColorants(resources);

        // Assert
        assertNotNull(colorants, "The colorants map should not be null.");
        assertEquals(1, colorants.size(), "The colorants map should contain one entry.");
        assertNotNull(colorants.get("Cyan"), "The colorant 'Cyan' should be present in the map.");
    }

    @Test
    public void testGetColorants_WithNoColorants() throws IOException {
        // Arrange
        PDResources resources = new PDResources();
        PDDeviceNAttributes deviceNAttributes = new PDDeviceNAttributes();
        
        // Act
        Map<String, PDSeparation> colorants = deviceNAttributes.getColorants(resources);

        // Assert
        assertNotNull(colorants, "The colorants map should not be null.");
        assertEquals(0, colorants.size(), "The colorants map should be empty when no colorants are defined.");
    }
}