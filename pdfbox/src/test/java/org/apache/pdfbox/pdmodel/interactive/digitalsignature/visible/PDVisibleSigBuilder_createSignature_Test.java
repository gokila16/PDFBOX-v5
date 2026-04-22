package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;

class PDVisibleSigBuilder_createSignature_Test {

    // Assuming PDVisibleSigBuilder is an existing class in the same package or imported.
    // For the purpose of this test, we assume its createSignature method behaves as described
    // in the test plan, specifically throwing IndexOutOfBoundsException when
    // pdSignatureField.getWidgets().get(0) is called on an empty list.

    @Test
    @DisplayName("createSignature_throwsIndexOutOfBoundsException_whenNoWidgets")
    void createSignature_throwsIndexOutOfBoundsException_whenNoWidgets() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // The original test passed null to PDSignatureField constructor, which caused a NullPointerException
        // when PDSignatureField internally tried to access methods on the null PDAcroForm.
        // We need to provide a valid (even if empty) PDAcroForm to prevent this NPE,
        // allowing the test to reach the intended IndexOutOfBoundsException.
        PDSignatureField pdSignatureField = new PDSignatureField(new PDAcroForm(new PDDocument()));
        PDPage page = new PDPage();
        String signerName = "test";

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.createSignature(pdSignatureField, page, signerName));
    }

    // The test methods 'createSignature_setsSignerName_whenSignerNameIsProvided' and
    // 'createSignature_doesNotSetSignerName_whenSignerNameIsEmpty' are omitted.
    // The test plan explicitly states that the necessary setup (pre-populating
    // PDSignatureField with PDAnnotationWidget) and assertions for these scenarios
    // are impossible under the given hard rules (e.g., "Cannot use new PDAnnotationWidget()",
    // "Cannot call pdSignatureField.getWidgets().add()", "Cannot assert pdSignature.getName()").
    // Furthermore, without a pre-populated widget, the call to createSignature would
    // result in an IndexOutOfBoundsException, preventing the code from reaching
    // the target branch for signerName logic.
    // According to Rule 16: "If a test scenario cannot be implemented, omit that test method entirely."
}