package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

class FDFDocument_getCatalog_Test {

    @Test
    void happyPathGetCatalog() throws IOException {
        FDFDocument instance = new FDFDocument();
        COSDictionary trailer = new COSDictionary(); // Assuming a trailer is created for the test
        COSDictionary root = new COSDictionary(); // Assuming a root is created for the test
        trailer.setItem(COSName.ROOT, root); // Set the root in the trailer
        instance.getDocument().setTrailer(trailer); // Corrected line to use the public API
        FDFCatalog catalog = instance.getCatalog();
        Assertions.assertNotNull(catalog);
    }

    @Test
    void edgeCaseGetCatalogWithNullRoot() throws IOException {
        FDFDocument instance = new FDFDocument();
        COSDictionary trailer = new COSDictionary(); // Assuming a trailer is created for the test
        trailer.clear(); // Ensure the trailer has no root
        instance.getDocument().setTrailer(trailer); // Corrected line to use the public API
        FDFCatalog catalog = instance.getCatalog();
        Assertions.assertNotNull(catalog);
    }

    @Test
    void expectedExceptionOnNullTrailer() throws Exception {
        FDFDocument instance = new FDFDocument();
        instance.getDocument().setTrailer(null); // Set trailer to null to trigger the exception
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCatalog());
    }
}