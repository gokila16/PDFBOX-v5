package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDDocument_getVersion_Test {

    @Test
    void getVersionHeaderLessThan1_4() throws Exception {
        // Scenario: Verifies that the method returns the header version when it is less than 1.4f, ignoring the catalog.
        // Covers branches: Branch 1 (false)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.3f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc); // Initialize PDDocument with the COSDocument
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Get the catalog from the PDDocument
        catalog.setVersion("1.5"); // This should be ignored
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.3f, result, 0.001f);
    }

    @Test
    void getVersionHeader1_4CatalogNull() throws Exception {
        // Scenario: Verifies that the method returns the header version when it is 1.4f and the catalog version is null.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.4f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion((String) null);
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.4f, result, 0.001f);
    }

    @Test
    void getVersionHeaderGreaterThan1_4CatalogNull() throws Exception {
        // Scenario: Verifies that the method returns the header version when it is greater than 1.4f and the catalog version is null.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.5f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion((String) null);
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.5f, result, 0.001f);
    }

    @Test
    void getVersionCatalogHigherThanHeader() throws Exception {
        // Scenario: Verifies that the method returns the catalog version when it is higher than the header version and both are >= 1.4f.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (try)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.4f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion("1.5");
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.5f, result, 0.001f);
    }

    @Test
    void getVersionHeaderHigherThanCatalog() throws Exception {
        // Scenario: Verifies that the method returns the header version when it is higher than the catalog version and both are >= 1.4f.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (try)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.6f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion("1.5");
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.6f, result, 0.001f);
    }

    @Test
    void getVersionHeaderEqualsCatalog() throws Exception {
        // Scenario: Verifies that the method returns the correct version when header and catalog versions are equal and >= 1.4f.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (try)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.4f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion("1.4");
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.4f, result, 0.001f);
    }

    @Test
    void getVersionCatalogInvalidFormat() throws Exception {
        // Scenario: Verifies that the method handles an invalid catalog version string gracefully (logs error) and returns the header version.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (catch)
        // Setup:
        COSDocument cosDoc = new COSDocument();
        cosDoc.setVersion(1.5f);
        COSDictionary trailer = new COSDictionary();
        cosDoc.setTrailer(trailer);
        COSDictionary catalogDict = new COSDictionary();
        trailer.setItem(COSName.CATALOG, catalogDict);
        PDDocument document = new PDDocument(cosDoc);
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        catalog.setVersion("invalid_version_string");
        // Method calls:
        float result = document.getVersion();
        // Assertions:
        Assertions.assertEquals(1.5f, result, 0.001f);
    }
}