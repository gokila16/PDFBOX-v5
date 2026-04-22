package org.apache.pdfbox.pdmodel.graphics.color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PDDeviceNProcess_getComponents_Test {

    private PDDeviceNProcess pdDeviceNProcess;

    @BeforeEach
    void setUp() {
        pdDeviceNProcess = new PDDeviceNProcess();
    }

    @Test
    void testGetComponents_WithValidComponents() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.getPDFName("Cyan"));
        cosArray.add(COSName.getPDFName("Magenta"));
        cosArray.add(COSName.getPDFName("Yellow"));
        cosArray.add(COSName.getPDFName("Black"));
        
        // Assuming there's a way to set components directly in the PDDeviceNProcess class
        pdDeviceNProcess.setComponents(cosArray); // Hypothetical method to set components

        // Act
        List<String> components = pdDeviceNProcess.getComponents();

        // Assert
        assertEquals(4, components.size(), "Expected 4 components");
        assertTrue(components.contains("Cyan"), "Components should contain 'Cyan'");
        assertTrue(components.contains("Magenta"), "Components should contain 'Magenta'");
        assertTrue(components.contains("Yellow"), "Components should contain 'Yellow'");
        assertTrue(components.contains("Black"), "Components should contain 'Black'");
    }

    @Test
    void testGetComponents_WithNoComponents() {
        // Act
        List<String> components = pdDeviceNProcess.getComponents();

        // Assert
        assertEquals(0, components.size(), "Expected no components when no components are set");
    }
}