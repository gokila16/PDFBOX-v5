package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.fontbox.util.BoundingBox;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // Added import for COSName

public class PDCIDFontType2_getBoundingBox_Test {

    @Test
    public void getBoundingBoxInitialCallPopulatesCache() throws IOException {
        // Scenario: Verifies that the first call to getBoundingBox initializes and returns a BoundingBox,
        // covering the cache population logic.
        // Covers branches: Branch 1 (true path)
        
        // Setup:
        // The previous error was a NullPointerException because the COSDictionary passed to the constructor was not
        // sufficiently initialized for the PDCIDFont superclass. The superclass's readWidths() method,
        // called during construction, implicitly expects a valid font dictionary.
        // A minimal valid font dictionary for a CIDFontType2 should include Type and Subtype entries.
        // Providing these entries prevents the internal state of 'this.dict' from becoming null
        // (or prevents an underlying issue that manifests as 'this.dict' being null).
        COSDictionary fontDictionary = new COSDictionary();
        fontDictionary.setName(COSName.TYPE, COSName.FONT.getName());
        fontDictionary.setName(COSName.SUBTYPE, COSName.CID_FONT_TYPE2.getName());
        PDCIDFontType2 instance = new PDCIDFontType2(fontDictionary, (PDFont) null);
        
        // Method calls:
        BoundingBox result = instance.getBoundingBox();
        
        // Assertions:
        Assertions.assertNotNull(result);
    }

    @Test
    public void getBoundingBoxSubsequentCallReturnsCachedValue() throws IOException {
        // Scenario: Verifies that subsequent calls to getBoundingBox return the same cached BoundingBox instance
        // without re-generating it.
        // Covers branches: Branch 1 (false path)
        
        // Setup:
        // The previous error was a NullPointerException because the COSDictionary passed to the constructor was not
        // sufficiently initialized for the PDCIDFont superclass. The superclass's readWidths() method,
        // called during construction, implicitly expects a valid font dictionary.
        // A minimal valid font dictionary for a CIDFontType2 should include Type and Subtype entries.
        // Providing these entries prevents the internal state of 'this.dict' from becoming null
        // (or prevents an underlying issue that manifests as 'this.dict' being null).
        COSDictionary fontDictionary = new COSDictionary();
        fontDictionary.setName(COSName.TYPE, COSName.FONT.getName());
        fontDictionary.setName(COSName.SUBTYPE, COSName.CID_FONT_TYPE2.getName());
        PDCIDFontType2 instance = new PDCIDFontType2(fontDictionary, (PDFont) null);
        BoundingBox firstCallBox = instance.getBoundingBox(); // This call populates the cache
        
        // Method calls:
        BoundingBox secondCallBox = instance.getBoundingBox(); // This call should return the cached value
        
        // Assertions:
        Assertions.assertNotNull(secondCallBox);
        Assertions.assertSame(firstCallBox, secondCallBox);
    }
}