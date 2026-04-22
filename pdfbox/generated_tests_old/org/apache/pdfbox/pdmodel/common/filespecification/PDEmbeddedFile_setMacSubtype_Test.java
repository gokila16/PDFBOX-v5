package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDEmbeddedFile_setMacSubtype_Test {

    private PDEmbeddedFile embeddedFile;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance to pass to the PDEmbeddedFile constructor
        PDDocument document = new PDDocument();
        embeddedFile = new PDEmbeddedFile(document);
    }

    @Test
    void testSetMacSubtype_WhenMacSubtypeIsNotNull_ShouldSetMacSubtype() {
        // Arrange
        String expectedMacSubtype = "com.example.myfile";
        
        // Act
        embeddedFile.setMacSubtype(expectedMacSubtype);
        
        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        assertEquals(expectedMacSubtype, params.getEmbeddedString(COSName.MAC, COSName.SUBTYPE), 
                     "The mac subtype should be set correctly in the COSDictionary.");
    }

    @Test
    void testSetMacSubtype_WhenMacSubtypeIsNull_ShouldNotSetMacSubtype() {
        // Arrange
        String expectedMacSubtype = null;
        
        // Act
        embeddedFile.setMacSubtype(expectedMacSubtype);
        
        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        // Ensure params is initialized
        if (params == null) {
            params = new COSDictionary();
            embeddedFile.getCOSObject().setItem(COSName.PARAMS, params);
        }
        assertEquals(null, params.getEmbeddedString(COSName.MAC, COSName.SUBTYPE), 
                     "The mac subtype should not be set when the input is null.");
    }

    @Test
    void testSetMacSubtype_WhenParamsAreNull_ShouldCreateParamsAndSetMacSubtype() {
        // Arrange
        String expectedMacSubtype = "com.example.anotherfile";
        
        // Act
        embeddedFile.setMacSubtype(expectedMacSubtype);
        
        // Assert
        COSDictionary params = embeddedFile.getCOSObject().getCOSDictionary(COSName.PARAMS);
        // Ensure params is initialized
        if (params == null) {
            params = new COSDictionary();
            embeddedFile.getCOSObject().setItem(COSName.PARAMS, params);
        }
        assertEquals(expectedMacSubtype, params.getEmbeddedString(COSName.MAC, COSName.SUBTYPE), 
                     "The mac subtype should be set correctly after creating a new COSDictionary.");
    }
}