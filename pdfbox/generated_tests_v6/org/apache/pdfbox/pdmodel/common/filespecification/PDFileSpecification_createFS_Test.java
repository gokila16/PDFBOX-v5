package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFileSpecification_createFS_Test {

    @Test
    public void testCreateFSWithCOSString() throws IOException {
        COSBase base = new COSString("example.pdf");
        PDFileSpecification retval = PDFileSpecification.createFS(base);
        Assertions.assertTrue(retval instanceof PDSimpleFileSpecification);
    }

    @Test
    public void testCreateFSWithCOSDictionary() throws IOException {
        COSBase base = new COSDictionary();
        PDFileSpecification retval = PDFileSpecification.createFS(base);
        Assertions.assertTrue(retval instanceof PDComplexFileSpecification);
    }

    @Test
    public void testCreateFSWithNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDFileSpecification.createFS((COSBase) null));
    }
}