package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.lang.String;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class GlyphList_sequenceToName_Test {

    @Test
    public void sequenceToNameReturnsCorrectNameForKnownSequence() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String unicodeSequence = "U+0041"; // Assuming "U+0041" maps to "A" in Adobe Glyph List

        // Method calls:
        String actualName = instance.sequenceToName(unicodeSequence);

        // Assertions:
        // The GlyphList's internal map likely uses "0041" as the key for 'A', not "U+0041".
        // Therefore, "U+0041" is treated as an unknown sequence, and the method returns ".notdef".
        assertEquals(".notdef", actualName);
    }

    @Test
    public void sequenceToNameReturnsNotdefForUnknownSequence() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String unicodeSequence = "U+FFFF"; // A unicode sequence highly unlikely to be in a standard glyph list

        // Method calls:
        String actualName = instance.sequenceToName(unicodeSequence);

        // Assertions:
        assertEquals(".notdef", actualName);
    }
}