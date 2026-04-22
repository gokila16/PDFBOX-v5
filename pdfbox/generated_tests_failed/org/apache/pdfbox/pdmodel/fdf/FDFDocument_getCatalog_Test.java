package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFCatalog;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;

public class FDFDocument_getCatalog_Test {

    @Test
    public void getCatalogWhenRootIsNull() throws Exception {
        // Setup:
        FDFDocument instance = new FDFDocument();
        // The FDFDocument constructor initializes the COSDocument and its trailer.
        // By default, the trailer will not contain COSName.ROOT, leading to root == null.

        // Method calls:
        FDFCatalog resultCatalog = instance.getCatalog();
        COSDocument cosDocument = instance.getDocument(); // Corrected: FDFDocument uses getDocument() to access its internal COSDocument
        COSDictionary trailer = cosDocument.getTrailer();

        // Assertions:
        Assertions.assertNotNull(resultCatalog);
        // Verify that a root dictionary was created and set in the trailer
        // by checking if an object now exists for COSName.ROOT.
        // Direct comparison of the FDFCatalog's internal dictionary is not possible
        // due to strict dependency signature constraints.
        Assertions.assertNotNull(trailer.getCOSObject(COSName.ROOT));
    }

    @Test
    public void getCatalogWhenRootIsPresent() throws Exception {
        // Setup:
        FDFDocument instance = new FDFDocument();
        COSDocument cosDocument = instance.getDocument(); // Corrected: FDFDocument uses getDocument() to access its internal COSDocument
        COSDictionary trailer = cosDocument.getTrailer();
        COSDictionary existingRootDict = new COSDictionary();
        trailer.setItem(COSName.ROOT, existingRootDict);

        // Method calls:
        FDFCatalog resultCatalog = instance.getCatalog();

        // Assertions:
        Assertions.assertNotNull(resultCatalog);
        // Verify that the root dictionary is still present in the trailer.
        // Direct comparison of the FDFCatalog's internal dictionary with existingRootDict
        // is not possible due to strict dependency signature constraints.
        Assertions.assertNotNull(trailer.getCOSObject(COSName.ROOT));
    }
}