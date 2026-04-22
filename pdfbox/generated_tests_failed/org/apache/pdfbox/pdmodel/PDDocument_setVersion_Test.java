package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;

public class PDDocument_setVersion_Test {

    @Test
    public void setVersion_noChangeIfSameVersion() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        PDDocumentCatalog pdDocumentCatalog = pdDocument.getDocumentCatalog();
        cosDocument.setVersion(1.4f);
        pdDocumentCatalog.setVersion(Float.toString(1.4f));

        // Method calls:
        pdDocument.setVersion(1.4f);

        // Assertions:
        Assertions.assertEquals(1.4f, pdDocument.getVersion());
        Assertions.assertEquals(1.4f, cosDocument.getVersion());
        Assertions.assertEquals("1.4", pdDocumentCatalog.getVersion());
    }

    @Test
    public void setVersion_noChangeIfDowngradeAttempted() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        PDDocumentCatalog pdDocumentCatalog = pdDocument.getDocumentCatalog();
        cosDocument.setVersion(1.5f);
        pdDocumentCatalog.setVersion(Float.toString(1.5f));

        // Method calls:
        pdDocument.setVersion(1.4f);

        // Assertions:
        Assertions.assertEquals(1.5f, pdDocument.getVersion());
        Assertions.assertEquals(1.5f, cosDocument.getVersion());
        Assertions.assertEquals("1.5", pdDocumentCatalog.getVersion());
    }

    @Test
    public void setVersion_upgradeFrom1_4OrHigher_updatesCatalogAndDocument() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        PDDocumentCatalog pdDocumentCatalog = pdDocument.getDocumentCatalog();
        cosDocument.setVersion(1.4f);
        pdDocumentCatalog.setVersion(Float.toString(1.4f));

        // Method calls:
        pdDocument.setVersion(1.5f);

        // Assertions:
        Assertions.assertEquals(1.5f, pdDocument.getVersion());
        Assertions.assertEquals(1.5f, cosDocument.getVersion());
        Assertions.assertEquals("1.5", pdDocumentCatalog.getVersion());
    }

    @Test
    public void setVersion_upgradeFromLessThan1_4_updatesDocumentOnly() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        PDDocumentCatalog pdDocumentCatalog = pdDocument.getDocumentCatalog();
        cosDocument.setVersion(1.3f);
        pdDocumentCatalog.setVersion(Float.toString(1.3f));

        // Method calls:
        pdDocument.setVersion(1.5f);

        // Assertions:
        Assertions.assertEquals(1.5f, pdDocument.getVersion());
        Assertions.assertEquals(1.5f, cosDocument.getVersion());
        Assertions.assertEquals("1.3", pdDocumentCatalog.getVersion()); // Catalog version should remain unchanged
    }
}