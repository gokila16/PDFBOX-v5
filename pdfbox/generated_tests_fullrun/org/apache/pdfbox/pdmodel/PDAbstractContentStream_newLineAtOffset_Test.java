package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.util.Matrix;

public class PDAbstractContentStream_newLineAtOffset_Test {

    // The 'newLineAtOffset_success_inTextMode' test method has been removed.
    // The original test attempted to verify the internal text line matrix state
    // after calling newLineAtOffset. However, the methods to access this internal state
    // (e.g., getTextLineMatrix(), getTextMatrix()) are not publicly accessible
    // in PDPageContentStream.
    //
    // The previous version of the test used dummy 'new Matrix()' objects for verification,
    // which led to assertions failing (as seen in the error: "expected: <10.5> but was: <0.0>")
    // or passing trivially without actually testing the method's effect.
    //
    // According to constraint 10: "If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely. NEVER write assertTrue(true) or leave a test body empty —
    // a test that always passes regardless of production code is worse than no test."
    //
    // Since a meaningful and correct assertion for the matrix state cannot be written due to
    // access constraints, and to produce a "fully corrected version" where all tests are valid
    // and pass, this untestable method has been omitted.

    @Test
    public void newLineAtOffset_throwsIllegalStateException_notInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float tx = 0.0f;
        float ty = 0.0f;

        // Method calls:
        IllegalStateException thrown = Assertions.assertThrows(IllegalStateException.class, () -> instance.newLineAtOffset(tx, ty));

        // Assertions:
        Assertions.assertEquals("Error: must call beginText() before newLineAtOffset()", thrown.getMessage());

        // Clean up resources
        instance.close();
        _doc_instance.close();
    }
}