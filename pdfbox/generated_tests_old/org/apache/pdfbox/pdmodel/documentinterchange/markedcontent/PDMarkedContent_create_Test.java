package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDMarkedContent_create_Test {

    @Test
    public void testCreateWithArtifactTag() {
        // Arrange
        COSName artifactTag = COSName.getPDFName("Artifact"); // Use a valid method to get a COSName
        COSDictionary properties = new COSDictionary();

        // Act
        PDMarkedContent markedContent = PDMarkedContent.create(artifactTag, properties);

        // Assert
        assertNotNull(markedContent, "Marked content should not be null");
    }

    @Test
    public void testCreateWithRegularTag() {
        // Arrange
        COSName regularTag = COSName.getPDFName("RegularTag"); // Use a valid method to get a COSName
        COSDictionary properties = new COSDictionary();

        // Act
        PDMarkedContent markedContent = PDMarkedContent.create(regularTag, properties);

        // Assert
        assertNotNull(markedContent, "Marked content should not be null");
    }
}