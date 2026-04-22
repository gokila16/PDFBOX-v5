package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDViewportDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDPage_setViewports_Test {

    private PDPage pdPage;

    @BeforeEach
    void setUp() {
        pdPage = new PDPage();
    }

    @Test
    void testSetViewports_WithValidViewports() {
        // Arrange
        List<PDViewportDictionary> viewports = new ArrayList<>();
        viewports.add(new PDViewportDictionary()); // Add a mock or stub object
        viewports.add(new PDViewportDictionary()); // Add another mock or stub object

        // Act
        pdPage.setViewports(viewports);

        // Assert
        COSArray expectedArray = (COSArray) pdPage.getCOSObject().getItem(COSName.VP);
        assertEquals(2, expectedArray.size(), "The number of viewports should match the input list size.");
    }

    @Test
    void testSetViewports_WithNullViewports() {
        // Act
        pdPage.setViewports(null);

        // Assert
        assertNull(pdPage.getCOSObject().getItem(COSName.VP), "The viewport entry should be removed when null is passed.");
    }
}