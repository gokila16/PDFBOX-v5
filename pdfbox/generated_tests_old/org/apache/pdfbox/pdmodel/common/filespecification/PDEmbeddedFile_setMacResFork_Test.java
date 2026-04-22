package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDEmbeddedFile_setMacResFork_Test {

    private PDEmbeddedFile embeddedFile;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance to pass to the PDEmbeddedFile constructor
        PDDocument document = new PDDocument();
        embeddedFile = new PDEmbeddedFile(document);
    }

    @Test
    void testSetMacResFork_WhenParamsIsNull_ShouldCreateParamsAndSetMacResFork() {
        // Arrange
        String expectedMacResFork = "SampleMacResFork";

        // Act
        embeddedFile.setMacResFork(expectedMacResFork);

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(expectedMacResFork, params.getEmbeddedString(COSName.MAC, COSName.RES_FORK), 
                     "The mac ResFork should be set correctly in the params dictionary.");
    }

    @Test
    void testSetMacResFork_WhenParamsAlreadyExists_ShouldUpdateMacResFork() {
        // Arrange
        String initialMacResFork = "InitialMacResFork";
        embeddedFile.setMacResFork(initialMacResFork);

        String updatedMacResFork = "UpdatedMacResFork";

        // Act
        embeddedFile.setMacResFork(updatedMacResFork);

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(updatedMacResFork, params.getEmbeddedString(COSName.MAC, COSName.RES_FORK), 
                     "The mac ResFork should be updated correctly in the params dictionary.");
    }

    @Test
    void testSetMacResFork_WhenMacResForkIsNull_ShouldNotChangeExistingParams() {
        // Arrange
        String initialMacResFork = "InitialMacResFork";
        embeddedFile.setMacResFork(initialMacResFork);

        // Act
        embeddedFile.setMacResFork(null);

        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        // Check if the mac ResFork is still the initial value
        assertEquals(initialMacResFork, params.getEmbeddedString(COSName.MAC, COSName.RES_FORK), 
                     "The mac ResFork should remain unchanged when null is passed.");
    }
}