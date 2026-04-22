package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationCaret_setSymbol_Test {

    @Test
    void setSymbolWithParagraphSymbol() throws Exception {
        FDFAnnotationCaret instance = new FDFAnnotationCaret();
        String symbol = "paragraph";
        Assertions.assertDoesNotThrow(() -> instance.setSymbol(symbol));
    }

    @Test
    void setSymbolWithNonParagraphSymbol() throws Exception {
        FDFAnnotationCaret instance = new FDFAnnotationCaret();
        String symbol = "test";
        Assertions.assertDoesNotThrow(() -> instance.setSymbol(symbol));
    }
}