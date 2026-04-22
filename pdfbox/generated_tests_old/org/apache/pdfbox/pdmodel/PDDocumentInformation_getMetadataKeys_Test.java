package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDDocumentInformation_getMetadataKeys_Test {

    private PDDocumentInformation documentInformation;

    @BeforeEach
    public void setUp() {
        // Create a new instance of PDDocumentInformation with some sample metadata
        documentInformation = new PDDocumentInformation();
        // Assuming there are methods to set metadata, using a hypothetical method
        documentInformation.setTitle("Sample Title");
        documentInformation.setAuthor("Sample Author");
        documentInformation.setSubject("Sample Subject");
    }

    @Test
    public void testGetMetadataKeys_ReturnsCorrectKeys() {
        // Act
        Set<String> metadataKeys = documentInformation.getMetadataKeys();

        // Assert
        Set<String> expectedKeys = new HashSet<>();
        expectedKeys.add("Title");
        expectedKeys.add("Author");
        expectedKeys.add("Subject");
        assertEquals(expectedKeys, metadataKeys, "The metadata keys should match the expected keys.");
    }

    @Test
    public void testGetMetadataKeys_ReturnsEmptySet_WhenNoMetadata() {
        // Arrange
        PDDocumentInformation emptyDocumentInformation = new PDDocumentInformation();

        // Act
        Set<String> metadataKeys = emptyDocumentInformation.getMetadataKeys();

        // Assert
        assertEquals(new HashSet<>(), metadataKeys, "The metadata keys should be empty when no metadata is set.");
    }
}