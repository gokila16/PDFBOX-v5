package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDPageLabels_getLabelsByPageIndices_Test {

    @Test
    void getLabelsByPageIndicesThrowsNullPointerExceptionWhenDocumentIsNull() throws Exception {
        // Setup: PDPageLabels instance = new PDPageLabels(/* PDDocument */null);
        PDPageLabels instance = new PDPageLabels((PDDocument) null);

        // Method calls & Assertions:
        Assertions.assertThrows(java.lang.NullPointerException.class, () -> instance.getLabelsByPageIndices());
    }
}