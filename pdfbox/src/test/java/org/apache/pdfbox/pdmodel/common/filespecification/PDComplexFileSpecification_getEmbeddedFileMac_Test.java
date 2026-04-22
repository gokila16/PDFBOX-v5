package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.pdmodel.common.filespec.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespec.PDEmbeddedFile;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;

public class PDComplexFileSpecification_getEmbeddedFileMac_Test {

    @Test
    void getEmbeddedFileMacReturnsNullWhenNoMacFileSet() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileMac();

        // Assertions:
        assertNull(result);
    }
}