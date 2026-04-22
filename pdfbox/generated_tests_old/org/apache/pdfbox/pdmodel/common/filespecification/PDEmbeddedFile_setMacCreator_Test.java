package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDEmbeddedFile_setMacCreator_Test {

    private PDEmbeddedFile embeddedFile;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance to pass to the PDEmbeddedFile constructor
        PDDocument document = new PDDocument();
        embeddedFile = new PDEmbeddedFile(document);
    }

    @Test
    void testSetMacCreator_WhenMacCreatorIsProvided_ShouldSetMacCreatorInParams() {
        // Arrange
        String expectedMacCreator = "MyMacCreator";

        // Act
        embeddedFile.setMacCreator(expectedMacCreator);

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(expectedMacCreator, params.getEmbeddedString(COSName.MAC, COSName.CREATOR), 
                     "The macCreator should be set correctly in the params.");
    }

    @Test
    void testSetMacCreator_WhenParamsAreNull_ShouldCreateParamsAndSetMacCreator() {
        // Arrange
        String expectedMacCreator = "AnotherMacCreator";

        // Act
        embeddedFile.setMacCreator(expectedMacCreator);

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(expectedMacCreator, params.getEmbeddedString(COSName.MAC, COSName.CREATOR), 
                     "The macCreator should be set correctly in the newly created params.");
    }

    @Test
    void testSetMacCreator_WhenMacCreatorIsNull_ShouldNotSetMacCreator() {
        // Arrange
        String initialMacCreator = "SomeMacCreator";
        embeddedFile.setMacCreator(initialMacCreator); // Set it first

        // Act
        embeddedFile.setMacCreator(null); // Attempt to set to null

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(initialMacCreator, params.getEmbeddedString(COSName.MAC, COSName.CREATOR), 
                     "The macCreator should remain unchanged when null is provided.");
    }
}