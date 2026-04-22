package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.IllegalStateException;
import org.apache.pdfbox.cos.COSArray; // Added import for COSArray

public class PDType0Font_addToSubset_Test {

    // The test 'addToSubsetThrowsIllegalStateExceptionWhenSubsettingDisabled' is omitted
    // because it requires setting the COSName.SUBSET flag to COSBoolean.FALSE.
    // COSBoolean is not available in the provided SOURCE FILE IMPORTS, and thus cannot be used
    // according to constraint #5. Without COSBoolean, it's not possible to correctly
    // set the boolean value for the subsetting flag to disable it and trigger the exception.

    @Test
    public void addToSubsetDoesNotThrowWhenSubsettingEnabled() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: The PDType0Font constructor requires a dictionary that represents a valid Type0 font.
        // An empty dictionary causes an IOException: "Missing descendant font array".
        // We need to add the minimal required entries to the dictionary.
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE0); // Type0 font subtype

        // Create a descendant font dictionary (e.g., a CIDFontType2 font)
        COSDictionary descendantFontDict = new COSDictionary();
        descendantFontDict.setItem(COSName.TYPE, COSName.FONT);
        descendantFontDict.setItem(COSName.SUBTYPE, COSName.CID_FONT_TYPE2); // CIDFontType2 subtype

        // Create a COSArray for DescendantFonts and add the descendant font dictionary
        COSArray descendantFontsArray = new COSArray();
        descendantFontsArray.add(descendantFontDict);

        // Add the DescendantFonts array to the main Type0 font dictionary
        dictionary.setItem(COSName.DESCENDANT_FONTS, descendantFontsArray);

        // The default behavior of PDType0Font with an empty dictionary is that subsetting is enabled
        // (willBeSubset() returns true because COSName.SUBSET is not present).
        // Therefore, explicitly setting COSName.SUBSET to true is not strictly necessary
        // and the original line had an incorrect value type (COSName instead of COSBoolean).
        // Removing the problematic line resolves the 'cannot find symbol variable SUBSET' error
        // and relies on the default behavior.
        PDType0Font instance = new PDType0Font(dictionary);
        int codePoint = 0;

        // Assertions:
        assertDoesNotThrow(() -> instance.addToSubset(codePoint));
    }
}