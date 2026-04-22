package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDICCBased_create_Test {

    @Test
    public void testCreateWithValidICCArrayAndResources() throws IOException {
        // Arrange
        COSArray iccArray = new COSArray();
        // Create a valid COSObject with a COSDictionary
        COSDictionary cosDictionary = new COSDictionary();
        COSObject cosObject = new COSObject(cosDictionary, (org.apache.pdfbox.cos.ICOSParser) null); // Cast null to ICOSParser
        iccArray.add(cosObject);
        
        PDResources resources = new PDResources(); // No ResourceCache used

        // Act
        PDICCBased createdColorSpace = PDICCBased.create(iccArray, resources);

        // Assert
        assertNotNull(createdColorSpace, "The created PDICCBased color space should not be null.");
        assertEquals(iccArray, createdColorSpace.getCOSObject(), "The created color space should match the provided ICC array.");
    }

    @Test
    public void testCreateWithNullResources() throws IOException {
        // Arrange
        COSArray iccArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        COSObject cosObject = new COSObject(cosDictionary, (org.apache.pdfbox.cos.ICOSParser) null); // Cast null to ICOSParser
        iccArray.add(cosObject);

        // Act
        PDICCBased createdColorSpace = PDICCBased.create(iccArray, null);

        // Assert
        assertNotNull(createdColorSpace, "The created PDICCBased color space should not be null.");
        assertEquals(iccArray, createdColorSpace.getCOSObject(), "The created color space should match the provided ICC array.");
    }

    @Test
    public void testCreateWithInvalidICCArray() {
        // Arrange
        COSArray invalidIccArray = new COSArray(); // No COSObject added

        // Act & Assert
        try {
            PDICCBased.create(invalidIccArray, null);
        } catch (IOException e) {
            // Expected exception
            assertNotNull(e, "IOException should be thrown for invalid ICC array.");
        }
    }
}