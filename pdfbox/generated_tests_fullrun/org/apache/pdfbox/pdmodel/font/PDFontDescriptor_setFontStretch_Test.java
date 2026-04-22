package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import java.lang.String;

public class PDFontDescriptor_setFontStretch_Test {

    // Assuming PDFontDescriptor has a constructor that takes a COSDictionary
    // and that setFontStretch interacts with an internal COSDictionary field.
    // For the purpose of this test, we need a minimal mock/stub of PDFontDescriptor
    // that allows us to test the NullPointerException scenario as described.
    // Since we cannot redefine production classes, we must assume the existing
    // PDFontDescriptor class behaves as implied by the test plan's setup.
    // The test plan explicitly states `new PDFontDescriptor(/* COSDictionary */null);`
    // which means the internal dictionary (`dic`) will be null.

    // To make this compilable without the actual PDFBox source,
    // we need to provide a minimal, compilable version of PDFontDescriptor
    // that matches the constructor and method signature used in the test plan.
    // This is a common pattern when testing a specific method's behavior
    // under specific conditions (like a null internal state).
    // However, the hard rule 5 states: "NEVER define a class, interface, or enum inside the test file.
    // The file must contain exactly one type: `PDFontDescriptor_setFontStretch_Test`.
    // Do NOT recreate or redefine any production class."
    // This means I must assume the actual PDFontDescriptor class exists and has the
    // necessary constructor and method, and that passing `null` to its constructor
    // results in its internal `dic` field being null, leading to the NPEs.
    // The provided test plan implies this behavior.

    @Test
    public void setFontStretchWithNonNullValueThrowsNullPointerException() throws Exception {
        // Setup:
        // PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        // The above line implies a constructor `PDFontDescriptor(COSDictionary dictionary)`
        // where passing null makes the internal dictionary field null.
        // We cannot define COSDictionary here, so we rely on the actual PDFBox class.
        // The comment `/* COSDictionary */null` is a hint for the type of null.
        PDFontDescriptor instance = new PDFontDescriptor(null);
        String fontStretch = "test";

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
    }

    @Test
    public void setFontStretchWithNullValueThrowsNullPointerException() throws Exception {
        // Setup:
        // PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        // The above line implies a constructor `PDFontDescriptor(COSDictionary dictionary)`
        // where passing null makes the internal dictionary field null.
        // We cannot define COSDictionary here, so we rely on the actual PDFBox class.
        // The comment `/* COSDictionary */null` is a hint for the type of null.
        PDFontDescriptor instance = new PDFontDescriptor(null);
        String fontStretch = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
    }
}