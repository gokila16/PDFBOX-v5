package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;

public class PDDocumentCatalog_setOCProperties_Test {

    @Test
    public void setOCPropertiesWithNull() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDOptionalContentProperties ocProperties = (PDOptionalContentProperties) null;
        document.setVersion(1.4f);

        // Method calls:
        catalog.setOCProperties(ocProperties);

        // Assertions:
        Assertions.assertEquals(null, catalog.getCOSObject().getItem(COSName.OCPROPERTIES));
        Assertions.assertEquals(1.4f, document.getVersion(), 0.001f);
    }

    @Test
    public void setOCPropertiesWithNonNullAndLowVersion() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDOptionalContentProperties ocProperties = new PDOptionalContentProperties();
        document.setVersion(1.4f);

        // Method calls:
        catalog.setOCProperties(ocProperties);

        // Assertions:
        COSBase ocPropertiesFromCatalog = catalog.getCOSObject().getItem(COSName.OCPROPERTIES);
        Assertions.assertNotNull(ocPropertiesFromCatalog);
        Assertions.assertTrue(ocPropertiesFromCatalog instanceof COSDictionary);
        Assertions.assertEquals(1.5f, document.getVersion(), 0.001f);
    }

    @Test
    public void setOCPropertiesWithNonNullAndHighVersion() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDOptionalContentProperties ocProperties = new PDOptionalContentProperties();
        document.setVersion(1.5f);

        // Method calls:
        catalog.setOCProperties(ocProperties);

        // Assertions:
        COSBase ocPropertiesFromCatalog = catalog.getCOSObject().getItem(COSName.OCPROPERTIES);
        Assertions.assertNotNull(ocPropertiesFromCatalog);
        Assertions.assertTrue(ocPropertiesFromCatalog instanceof COSDictionary);
        Assertions.assertEquals(1.5f, document.getVersion(), 0.001f);
    }
}