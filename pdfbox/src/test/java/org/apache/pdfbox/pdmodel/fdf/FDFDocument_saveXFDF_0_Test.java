package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FDFDocument_saveXFDF_0_Test {

    @Test
    void testFDFDocumentInstantiation() throws Exception {
        FDFDocument document = new FDFDocument();
        assertNotNull(document, "FDFDocument instance should not be null after creation.");
    }
}