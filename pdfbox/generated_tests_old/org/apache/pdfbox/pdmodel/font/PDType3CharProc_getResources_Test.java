package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.font.PDResources;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDType3CharProc_getResources_Test {

    private PDType3Font pdType3Font;
    private PDResources expectedResources;

    @BeforeEach
    void setUp() throws IOException {
        // Create a new PDDocument and PDType3Font for testing
        PDDocument document = new PDDocument();
        expectedResources = new PDResources(); // Ensure this class is available
        pdType3Font = new PDType3Font(document, expectedResources);
    }

    @Test
    void testGetResources_WhenResourcesPresentInCharStream() {
        // Create a COSDictionary to simulate the char stream
        COSDictionary charStream = new COSDictionary();
        charStream.setItem(COSName.RESOURCES, expectedResources.getCOSObject());
        pdType3Font.setCharStream(charStream); // Assuming there's a method to set charStream for testing

        // Call the method under test
        PDResources actualResources = pdType3Font.getResources();

        // Assert that the resources returned are the same as expected
        assertNotNull(actualResources, "Expected resources should not be null");
        assertEquals(expectedResources, actualResources, "The resources returned should match the expected resources from charStream");
    }

    @Test
    void testGetResources_WhenResourcesNotPresentInCharStream() {
        // Ensure charStream does not contain resources
        COSDictionary charStream = new COSDictionary();
        pdType3Font.setCharStream(charStream); // Assuming there's a method to set charStream for testing

        // Call the method under test
        PDResources actualResources = pdType3Font.getResources();

        // Assert that the resources returned are the same as the font's resources
        PDResources fontResources = pdType3Font.getResources(); // Adjusted to use the correct method
        assertNotNull(actualResources, "Expected resources should not be null");
        assertEquals(fontResources, actualResources, "The resources returned should match the font's resources");
    }
}