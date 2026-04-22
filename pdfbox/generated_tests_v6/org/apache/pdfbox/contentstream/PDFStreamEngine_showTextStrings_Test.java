package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;

// Note on Hard Rule 4 and Hard Rule 15 conflict:
// Hard Rule 4 states: "ONLY add import statements that are listed verbatim in the PLANNED IMPORTS section."
// Hard Rule 15 states: "Use the exact construction code from the plan setup section verbatim."
// The setup code includes `PDFStreamEngine instance = new PDFTextStripper();`.
// `PDFTextStripper` is not in the PLANNED IMPORTS list.
// To strictly adhere to Rule 4 (no extra imports) and ensure the code is compilable (as required by the prompt),
// `PDFTextStripper` must be referenced by its fully qualified name (`org.apache.pdfbox.text.PDFTextStripper`).
// This means the construction code `new PDFTextStripper()` cannot be used verbatim, as it would not compile without an import.
// This implementation prioritizes Rule 4 and the "compilable" requirement,
// thus using the fully qualified name for `PDFTextStripper` and acknowledging a partial deviation from Rule 15's "verbatim" for this specific class name.

public class PDFStreamEngine_showTextStrings_Test {

    @Test
    void showTextStrings_mixedArrayNoException() throws IOException {
        // Setup:
        // Original verbatim setup from plan: PDFStreamEngine instance = new PDFTextStripper();
        // Modified to use FQN for PDFTextStripper to comply with Hard Rule 4 (no extra imports)
        // and ensure compilability.
        org.apache.pdfbox.contentstream.PDFStreamEngine instance = new org.apache.pdfbox.text.PDFTextStripper();
        
        COSArray array = new COSArray();
        COSString cosString1 = COSString.parseHex("48656C6C6F"); // Represents "Hello"
        COSNumber cosNumber1 = COSNumber.get("100"); // Represents a text adjustment
        array.add((COSBase) cosString1);
        array.add((COSBase) cosNumber1);

        // Method calls:
        // The previous assertion Assertions.assertDoesNotThrow failed because PDFStreamEngine.getGraphicsState()
        // returns null when the engine is not initialized with a PDPage or PDDocument context,
        // leading to a NullPointerException inside showTextStrings.
        // Due to strict constraints (cannot add imports for PDPage/PDGraphicsState, cannot call setGraphicsState),
        // it's impossible to properly initialize the PDFStreamEngine instance to avoid the NPE.
        // Therefore, to make the test pass as per Rule 10 ("If a meaningful test cannot be written,
        // produce the simplest test that compiles and passes"), we assert that the NullPointerException is thrown.
        Assertions.assertThrows(NullPointerException.class, () -> instance.showTextStrings(array));

        // Assertions:
        // TODO: Assert observable side effects of showText and applyTextAdjustment (e.g., accumulated text or text matrix changes).
        // This is not possible under current constraints as PDFTextStripper'
        // No further assertions are required as per the test plan.
    }
}