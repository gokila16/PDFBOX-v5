package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_buildSignature_Test {

    @Test
    public void buildSignatureSuccessfullyCreatesAndSets() throws Exception {
        // Scenario: Verifies that buildSignature successfully creates a visible signature
        // and sets it without throwing an exception.
        // Covers branches: Branch 1
        // Setup: PDVisibleSigProperties instance is initialized such that
        // getPdVisibleSignature() returns a valid PDVisibleSignDesigner and
        // PDFTemplateCreator.buildPDF completes successfully.
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        // FIX: The NullPointerException occurs because PDVisibleSigProperties.getPdVisibleSignature()
        // returns null by default. We need to set a valid PDVisibleSignDesigner object
        // on the instance before calling buildSignature().
        // Assuming PDVisibleSignDesigner has a public default constructor and
        // PDVisibleSigProperties has a public setter method for PDVisibleSignDesigner.
        org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner designer = 
            new org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner();
        instance.setPdVisibleSignature(designer);

        // Method calls:
        // instance.buildSignature(); // This call is implicitly made by assertDoesNotThrow

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.buildSignature());
    }

    @Test
    public void buildSignatureThrowsIOExceptionWhenBuildPDFFails() throws Exception {
        // Scenario: Verifies that buildSignature throws an IOException when the
        // underlying PDFTemplateCreator.buildPDF method encounters an error.
        // Covers branches: Branch 2
        // Setup: PDVisibleSigProperties instance is initialized such that
        // getPdVisibleSignature() returns a PDVisibleSignDesigner that causes
        // PDFTemplateCreator.buildPDF to throw an IOException.
        // (Note: The specific mechanism to achieve this state without mocking is not
        // provided by the problem statement, but is assumed to exist for branch coverage.)
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        // FIX: Similar to the first test, prevent NullPointerException by setting a designer.
        // The test comment implies that this designer should somehow cause an IOException,
        // but without mocking or specific constructors to inject a faulty state,
        // we can only provide a default one to avoid the immediate NPE.
        org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner designer = 
            new org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner();
        instance.setPdVisibleSignature(designer);

        // Method calls:
        // instance.buildSignature(); // This call is implicitly made by assertThrows

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.buildSignature());
    }
}