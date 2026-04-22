package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDOptionalContentProperties;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_setOCProperties_Test {

    @Test
    public void setOCProperties_happyPath() throws IOException {
        PDOptionalContentProperties ocProperties = new PDOptionalContentProperties();
        // TODO: Add groups or properties to ocProperties as needed for the test
        PDDocument document = new PDDocument(); // Assuming PDDocument is a class that has a method to set version
        PDDocumentCatalog catalog = new PDDocumentCatalog(document); // Assuming PDDocumentCatalog is a class that has a method to set OC properties
        catalog.setOCProperties(ocProperties);
        
        Assertions.assertNotNull(catalog.getOCProperties());
        Assertions.assertEquals(ocProperties, catalog.getOCProperties());
    }

    @Test
    public void setOCProperties_versionIncrement() throws IOException {
        PDOptionalContentProperties ocProperties = new PDOptionalContentProperties();
        PDDocument document = new PDDocument(); // Assuming PDDocument is a class that has a method to set version
        document.setVersion(1.0f); // Set initial version lower than 1.5
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        catalog.setOCProperties(ocProperties);
        
        Assertions.assertEquals(1.5f, document.getVersion());
    }

    @Test
    public void setOCProperties_nullInput() throws Exception {
        PDDocument document = new PDDocument(); // Assuming PDDocument is a class that has a method to set version
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        
        Assertions.assertThrows(NullPointerException.class, () -> catalog.setOCProperties((PDOptionalContentProperties) null));
    }
}