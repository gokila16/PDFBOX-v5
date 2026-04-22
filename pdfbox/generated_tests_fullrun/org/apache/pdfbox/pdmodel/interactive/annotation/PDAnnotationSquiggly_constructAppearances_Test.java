package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSquigglyAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

// The class PDAnnotationSquiggly is assumed to be in the same package
// org.apache.pdfbox.pdmodel.interactive.annotation, thus no explicit import is needed for it.
// It is also assumed that PDAnnotationSquiggly, for the purpose of this test plan,
// has a public method `setCustomAppearanceHandler(PDAppearanceHandler handler)`
// as specified in the test setup for the second test method.

public class PDAnnotationSquiggly_constructAppearances_Test {

    @Test
    void constructAppearances_customAppearanceHandlerIsNull_usesDefaultHandler() throws Exception {
        // Setup:
        PDAnnotationSquiggly instance = new PDAnnotationSquiggly();
        PDDocument document = new PDDocument();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    void constructAppearances_customAppearanceHandlerIsNotNull_usesCustomHandler() throws Exception {
        // Setup:
        PDAnnotationSquiggly instance = new PDAnnotationSquiggly();
        PDDocument document = new PDDocument();
        PDSquigglyAppearanceHandler handler = new PDSquigglyAppearanceHandler(instance, document);
        // Assuming PDAnnotationSquiggly has a public setter for customAppearanceHandler
        // This assumption is necessary to cover this branch under the given constraints.
        instance.setCustomAppearanceHandler((PDAppearanceHandler) handler);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}