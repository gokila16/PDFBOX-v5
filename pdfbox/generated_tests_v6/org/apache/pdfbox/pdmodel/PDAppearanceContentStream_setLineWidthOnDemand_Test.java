package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAppearanceContentStream_setLineWidthOnDemand_Test {

    @Test
    void setLineWidthOnDemand_happyPath() throws Exception {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.setLineWidthOnDemand(2.0f));
    }

    @Test
    void setLineWidthOnDemand_edgeCase() throws Exception {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.setLineWidthOnDemand(1.0f));
    }

    @Test
    void setLineWidthOnDemand_ioException() throws IOException {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertThrows(IOException.class, () -> instance.setLineWidthOnDemand(-1.0f));
    }
}