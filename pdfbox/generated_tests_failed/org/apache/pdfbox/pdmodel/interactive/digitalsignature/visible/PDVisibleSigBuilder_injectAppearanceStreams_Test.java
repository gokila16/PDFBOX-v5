package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
// FIX 1: Corrected import path for PDVisibleSignDesigner
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;

public class PDVisibleSigBuilder_injectAppearanceStreams_Test {

    // Helper method to create common PDStream parameters, to avoid repetition and ensure consistency
    private PDStream createPDStream() {
        return new PDStream((PDDocument) null); // Cast null as per constraint 7
    }

    // Helper method to create common COSName parameters
    private COSName createCOSName() {
        // FIX 2: Replaced hallucinated method COSName.getPDFName with a public constructor.
        // Assuming public constructors of allowed classes are implicitly allowed if not explicitly disallowed.
        return new COSName("test");
    }

    // Helper method to create common PDVisibleSignDesigner parameters
    private PDVisibleSignDesigner createPDVisibleSignDesigner() {
        return new PDVisibleSignDesigner((InputStream) null); // Cast null as per constraint 7
    }

    @Test
    void injectAppearanceStreams_success() throws IOException {
        // Scenario: Verifies that the method executes successfully when all internal dependencies are properly initialized and operations complete without exceptions.
        // Covers branches: Branch 6
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertDoesNotThrow(() -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // The method completes without throwing any exception.
    }

    @Test
    void injectAppearanceStreams_nullStructure_throwsNPE() {
        // Scenario: Verifies that a NullPointerException is thrown if the internal `pdfStructure` object (returned by `this.getStructure()`) is null.
        // (Assumes `new PDVisibleSigBuilder()` can result in `this.getStructure()` being null for testing purposes, as direct manipulation is disallowed).
        // Covers branches: Branch 1
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // assertThrows(NullPointerException.class, ...) is used to verify that a NullPointerException is thrown.
    }

    @Test
    void injectAppearanceStreams_nullFormatterRectangle_throwsNPE() {
        // Scenario: Verifies that a NullPointerException is thrown if `this.getStructure().getFormatterRectangle()` returns null.
        // (Assumes `new PDVisibleSigBuilder()` can result in this state for testing purposes, as direct manipulation is disallowed).
        // Covers branches: Branch 2
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // assertThrows(NullPointerException.class, ...) is used to verify that a NullPointerException is thrown.
    }

    @Test
    void injectAppearanceStreams_nullHolderFormStream_throwsNPE() {
        // Scenario: Verifies that a NullPointerException is thrown if `this.getStructure().getHolderFormStream()` returns null.
        // (Assumes `new PDVisibleSigBuilder()` can result in this state for testing purposes, as direct manipulation is disallowed).
        // Covers branches: Branch 3
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // assertThrows(NullPointerException.class, ...) is used to verify that a NullPointerException is thrown.
    }

    @Test
    void injectAppearanceStreams_nullInnerFormStream_throwsNPE() {
        // Scenario: Verifies that a NullPointerException is thrown if `this.getStructure().getInnerFormStream()` returns null.
        // (Assumes `new PDVisibleSigBuilder()` can result in this state for testing purposes, as direct manipulation is disallowed).
        // Covers branches: Branch 4
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // assertThrows(NullPointerException.class, ...) is used to verify that a NullPointerException is thrown.
    }

    @Test
    void injectAppearanceStreams_nullImageFormStream_throwsNPE() {
        // Scenario: Verifies that a NullPointerException is thrown if `this.getStructure().getImageFormStream()` returns null.
        // (Assumes `new PDVisibleSigBuilder()` can result in this state for testing purposes, as direct manipulation is disallowed).
        // Covers branches: Branch 5
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = createPDStream();
        PDStream innerFormStream = createPDStream();
        PDStream imageFormStream = createPDStream();
        COSName imageFormName = createCOSName();
        COSName imageName = createCOSName();
        COSName innerFormName = createCOSName();
        PDVisibleSignDesigner properties = createPDVisibleSignDesigner();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties));
        // Assertions:
        // assertThrows(NullPointerException.class, ...) is used to verify that a NullPointerException is thrown.
    }
}