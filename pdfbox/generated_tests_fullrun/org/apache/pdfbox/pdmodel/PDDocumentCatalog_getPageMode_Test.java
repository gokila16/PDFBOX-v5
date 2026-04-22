package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PageMode;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;

public class PDDocumentCatalog_getPageMode_Test {

    @Test
    public void getPageModeReturnsUseNoneWhenPageModeIsNotPresent() throws Exception {
        // Scenario: Verifies that `getPageMode` returns `PageMode.USE_NONE` when the `PAGE_MODE` entry is not present in the underlying dictionary.
        // Covers branches: Branch 1 (mode is null)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDDocumentCatalog catalog = new PDDocumentCatalog(document, dictionary); // Pass both document and dictionary
        // Method calls:
        PageMode result = catalog.getPageMode();
        // Assertions:
        Assertions.assertEquals(PageMode.USE_NONE, result);
    }

    @Test
    public void getPageModeReturnsCorrectPageModeWhenValidStringIsPresent() throws Exception {
        // Scenario: Verifies that `getPageMode` returns the correct `PageMode` enum when a valid `PAGE_MODE` string (e.g., "UseOutlines") is present in the underlying dictionary.
        // Covers branches: Branch 1 (mode is not null), Branch 2 (PageMode.fromString(mode) succeeds), Branch 3 (IllegalArgumentException is not caught)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setString(COSName.PAGE_MODE, "UseOutlines");
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDDocumentCatalog catalog = new PDDocumentCatalog(document, dictionary); // Pass both document and dictionary
        // Method calls:
        PageMode result = catalog.getPageMode();
        // Assertions:
        Assertions.assertEquals(PageMode.USE_OUTLINES, result);
    }

    @Test
    public void getPageModeReturnsUseNoneWhenInvalidStringIsPresent() throws Exception {
        // Scenario: Verifies that `getPageMode` returns `PageMode.USE_NONE` when an invalid `PAGE_MODE` string is present, causing `PageMode.fromString` to throw an `IllegalArgumentException`.
        // Covers branches: Branch 1 (mode is not null), Branch 2 (PageMode.fromString(mode) throws IllegalArgumentException), Branch 3 (IllegalArgumentException is caught)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setString(COSName.PAGE_MODE, "InvalidModeString");
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDDocumentCatalog catalog = new PDDocumentCatalog(document, dictionary); // Pass both document and dictionary
        // Method calls:
        PageMode result = catalog.getPageMode();
        // Assertions:
        Assertions.assertEquals(PageMode.USE_NONE, result);
    }
}