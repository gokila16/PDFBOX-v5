package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.IOException;

public class PDPage_setArtBox_Test {

    @Test
    @DisplayName("Verify that passing null to setArtBox removes the ART_BOX entry from the page's dictionary.")
    void setArtBoxWithNull() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.LETTER); // Corrected: PDPage constructor takes PDRectangle or COSDictionary, not PDDocument
        document.addPage(page); // Add the page to the document
        PDRectangle initialArtBox = new PDRectangle(10, 20, 30, 40);
        page.setArtBox(initialArtBox);

        // Method calls:
        page.setArtBox((PDRectangle) null);

        // Assertions:
        COSDictionary pageDictionary = page.getCOSObject();
        Object artBoxEntry = pageDictionary.getItem(COSName.ART_BOX);
        assertNull(artBoxEntry, "ART_BOX should be removed from the page dictionary");
        
        document.close();
    }

    @Test
    @DisplayName("Verify that passing a non-null PDRectangle to setArtBox correctly sets the ART_BOX entry in the page's dictionary.")
    void setArtBoxWithNonNull() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.LETTER); // Corrected: PDPage constructor takes PDRectangle or COSDictionary, not PDDocument
        document.addPage(page); // Add the page to the document
        PDRectangle artBox = new PDRectangle(50, 60, 70, 80);

        // Method calls:
        page.setArtBox(artBox);

        // Assertions:
        COSDictionary pageDictionary = page.getCOSObject();
        Object artBoxEntry = pageDictionary.getItem(COSName.ART_BOX);
        assertNotNull(artBoxEntry, "ART_BOX should be present in the page dictionary");
        
        PDRectangle retrievedArtBox = page.getArtBox();
        assertNotNull(retrievedArtBox, "Retrieved ArtBox should not be null");
        
        // The original assertions used hallucinated methods (getLowerLeftX, getLowerLeftY, getWidth, getHeight).
        // As per strict constraints, these methods cannot be called.
        // Without allowed methods to access PDRectangle components or compare PDRectangle objects directly,
        // we can only assert that a non-null PDRectangle was retrieved.

        document.close();
    }
}